package Model;

import java.awt.Color;
import java.awt.image.BufferedImage;
import java.beans.PropertyChangeListener;
import java.beans.PropertyEditorSupport;
import java.util.Stack;

/**
 * This class creates a model for the mandelbrot set explorer containing all the information and interacts with the calculator to obtain all the necessary information.
 */

public class MandelbrotModel {

    private PropertyEditorSupport notifier;

    private int[][] mandelbrotData;

    private MandelbrotCalculator calculator = new MandelbrotCalculator();

    //initialised the variables that will be used to calculate the mandelbrot set
    private int yResolution = 800;
    private int xResolution = 800;
    private int max_iteration = 50;
    private double magnification = 0;
    /**
     * This is a stack of saved values in the model to be used by undo.
     */
    private Stack<double[]> stackOfValues = new Stack<>(); 
    private Stack<double[]> redoStack = new Stack<>(); 

    
    private double initialMinReal = -2.0;
    private double initialMaxReal = 0.7;
    private double initialMinImaginary = -1.25;
    private double initialMaxImaginary = 1.25;
    private int initialMaxIterations = 50;
    private double defaultRadiusSquared = 4.0;

    private int colour = Color.BLACK.getRGB();

    /**
     * This is the public constructor that take creates a new notifier object .
     */
    public MandelbrotModel() {
        this.notifier = new PropertyEditorSupport(this);
    }

    /** Register a listener so it will be notified of any changes.
     * @param listener these are the view(s) for the model
     */
    public void addListener(PropertyChangeListener listener) {
        notifier.addPropertyChangeListener(listener);
    }

    /** Broadcast most recent change to all listeners. */
    private void update() {
        notifier.firePropertyChange();
        

    }

    /**
     * This saves the state of values in the model and adds it to a stack to be used by undo.
     */

    private void saveCurrentState() {
        double[] tempArray = {initialMinReal,initialMaxReal, initialMinImaginary, initialMaxImaginary, (double) initialMaxIterations, defaultRadiusSquared, (double) max_iteration, (double) colour, magnification};
        
        stackOfValues.push(tempArray);

    }

    /**
     * This is a version of saveCurrentState that simply returns the current parameters as a double array for use.
     * 
     * @return a double array of parameter values
     */

    private double[] returnCurrentState() {
        double[] tempArray = {initialMinReal,initialMaxReal, initialMinImaginary, initialMaxImaginary, (double) initialMaxIterations, defaultRadiusSquared, (double) max_iteration, (double) colour, magnification};
        
        return tempArray;

    }



    /**
     * This retrieves the mandelbrot set data and saves in the model for the passed in values
     * 
     * 
     * @param initialMinReal the lower real bound for the complex constant C (equivalent to lower bound X value in Mandelbrot set)
     * @param initialMaxReal the upper real bound for the complex constant C (equivalent to upper bound X value in Mandelbrot set)
     * @param initialMinImaginary the lower imaginary bound for the complex constant C (equivalent to lower bound Y value in Mandelbrot set)
     * @param initialMaxImaginary the upper imaginary bound for the complex constant C (equivalent to upper bound Y value in Mandelbrot set)
     * @param initialMaxIterations the maximum number of iterations to iterate the complex formula
     * @param defaultRadiusSquared the squared of the radius to use when determining whether Z escaped the circle in the complex plain or remained bounded.
    */
    private void calculateMandelbrot(double initialMinReal, double initialMaxReal,double initialMinImaginary, double initialMaxImaginary, int initialMaxIterations, double defaultRadiusSquared) {
        
        this.mandelbrotData = calculator.calcMandelbrotSet(xResolution, yResolution, initialMinReal,initialMaxReal, initialMinImaginary, initialMaxImaginary, initialMaxIterations, defaultRadiusSquared);
        
    }

    /**
     * Uses the mandelbrot set data to generate a (buffered) image.
     * 
     * @return the mandelbrot set as a buffered image
     */

    public BufferedImage getImage() {
        
        
        
        calculateMandelbrot(initialMinReal,initialMaxReal, initialMinImaginary, initialMaxImaginary, max_iteration, defaultRadiusSquared);
        int width = xResolution;
        int height = yResolution;

        /**
         * The code below was adapted from an example from a stackOverflow post from Jool. Accessible at: https://stackoverflow.com/a/14860629
         * Last accessed: 27/11/2025 
         */


        //////////start of adapted code/////////
        BufferedImage img = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        System.out.println("The rbg in black is : " + Color.BLACK.getRGB());
        System.out.println("The rbg in WHITE is : " + Color.WHITE.getRGB());
        
        if (colour == Color.BLACK.getRGB()) {
            for (int row = 0; row < height; row++) {
                for (int column = 0; column < width; column++){
                    if (mandelbrotData[row][column] >= max_iteration){ 
                        img.setRGB(column, row, Color.BLACK.getRGB());
                    } else{
                        img.setRGB(column, row, Color.WHITE.getRGB());
                    }
                }     
            }

        } else{
            for (int row = 0; row < height; row++) {
                for (int column = 0; column < width; column++){
                    
                    img.setRGB(column, row, colour*(mandelbrotData[row][column]/max_iteration));
                    
                }     
            }

        }
        
        //////////end of adapted code//////////////
        return img;
    }
    
    /**
     * This sets the colour to be used to render the mandelbrot set image.
     * 
     * @param color the colour to render the image in
     */
    public void setColor(String color) {
        saveCurrentState(); //this is used if one wants to undo to the last colour.

        if (color.equals("red")) {
            colour = Color.RED.getRGB();
            
        } else if (color.equals("blue")) {
            colour = Color.BLUE.getRGB();
            
        } else {
            colour = Color.BLACK.getRGB();
        }

        update(); //sends an update to the listeners
    }

    /**
     * Changes the real and imaginary boudns for the mandelbrot set based on the size and where the zoom box is drawn in the view.
     * 
     * @param x1Frac how far in the x-axis the zoom box starts
     * @param y1Frac how far in the y-axis the zoom box starts
     * @param x2Frac how far in the x-axis the zoom box ends
     * @param y2Frac how far in the x-axis the zoom box ends
     */
    public void zoom(double x1Frac, double y1Frac, double x2Frac, double y2Frac) {
        System.out.println("We are zooming///////////");
        saveCurrentState();
        double absoluteValueX =  Math.abs(initialMaxReal - initialMinReal);
        System.out.println("Absolute value x: " + absoluteValueX);
        double absoluteValueY =  Math.abs(initialMaxImaginary - initialMinImaginary);

        
        this.initialMaxReal -= (absoluteValueX - (x2Frac*absoluteValueX));
        System.out.println("INITIAL Max REAL: " + initialMaxReal);
        this.initialMinReal  += (x1Frac*absoluteValueX);
        System.out.println("INITIAL MIN REAL: " + initialMinReal);
        
        this.initialMaxImaginary -= (absoluteValueY - (y2Frac*absoluteValueY));
        System.out.println("INITIAL max imaginary: " + initialMaxImaginary);
        this.initialMinImaginary += (y1Frac*absoluteValueY);
        System.out.println("INITIAL MIN imaginary: " + initialMaxReal);
        
        update(); //inform the viewer(s)   
    }

    /**
     * This shifts the bounds of the mandelbrot set based on a click away from the centre of the image shifting the image and effectively panning the image.
     * 
     * @param shiftX the amount to offsett the reals
     * @param shiftY the amount to offset the imaginary numbers
     */
    public void pan(double shiftX, double shiftY) {
        System.out.println("We are PANNING///////////");
        saveCurrentState();
        double absoluteValueX =  Math.abs(initialMaxReal - initialMinReal);
        System.out.println("Absolute value x: " + absoluteValueX);
        double absoluteValueY =  Math.abs(initialMaxImaginary - initialMinImaginary);

        
        //this.initialMaxReal = this.initialMinReal  +(mouseReleasedFromTopX*absoluteValueX);
        
        this.initialMinReal  += (shiftX*(absoluteValueX/2));
        System.out.println("The value of shiftX is: " + shiftX + ". The value in psca eis : " + shiftX*(absoluteValueX/2));
        this.initialMaxReal  += (shiftX*(absoluteValueX/2));
        System.out.println("INITIAL Max REAL: " + initialMaxReal);
        System.out.println("INITIAL MIN REAL: " + initialMinReal);
        
        //this.initialMaxImaginary = this.initialMinImaginary + (mouseReleasedFromTopY*absoluteValueY);
        
        this.initialMinImaginary += (shiftY*(absoluteValueY/2));
        this.initialMaxImaginary += (shiftY*(absoluteValueY/2));
        System.out.println("INITIAL max imaginary: " + initialMaxImaginary);
        System.out.println("INITIAL MIN imaginary: " + initialMaxReal);
        
        
        update();
    }


    /**
     * Calculates the amount of zoom/ magnification.
     * 
     * @param zoomArea the area of the zoom selction area
     */

    public void calculateMagnifcation(int zoomArea) {
        if (magnification == (double) 0){
            magnification = ( (double) (xResolution * yResolution) / (double) zoomArea );

        } else{ //continuously increased the magnificcation if one already exists
            magnification = ((double) (xResolution * yResolution)/ (double) zoomArea ) * magnification;
        }
        
    }

    /**
     * Getter for the magnnification amount
     * 
     * @return the amount of zoom/magnification
     */
    public double getMagnification(){
        return Math.round(magnification);
    }

    
    /**
     * This is the undo method. It restores the values of the parameters to that of the most recent state.
     */
    public void resetToPreviousState(){
        

        if (stackOfValues.isEmpty()){
            //if undo is empty it means we are in the first state so just in case ensure that.
            resetState();
        } else{
            redoStack.push(returnCurrentState()); //this is dpne just incase a redo is needed.
            double[] tempArray = stackOfValues.pop();
            
            initialMinReal = tempArray[0];
            initialMaxReal = tempArray[1];
            initialMinImaginary = tempArray[2];
            initialMaxImaginary = tempArray[3];
            initialMaxIterations = (int) tempArray[4];
            defaultRadiusSquared = tempArray[5];
            max_iteration = (int) tempArray[6];
            colour = (int) tempArray[7];
            this.magnification = tempArray[8];

            update(); 
        }

    }

    /**
     * Restores the state of the instance to the iniitial default values.
     */

    public void resetState(){
        
        this.max_iteration = 50;
        this.magnification = 0;
        this.stackOfValues.clear();
        this.initialMinReal = -2.0;
        this.initialMaxReal = 0.7;
        this.initialMinImaginary = -1.25;
        this.initialMaxImaginary = 1.25;
        this.initialMaxIterations = 50;
        this.defaultRadiusSquared = 4.0;
        this.colour = Color.BLACK.getRGB();


        //we've reset so all stacks ned to be emptied
        redoStack.clear();
        stackOfValues.clear();

        update(); //informs the views

    }

    /**
     * This reverses the effects of undo by getting from the redo stack.
     */

    public void redo(){

        saveCurrentState();
        System.out.println("The size of redoStaxk: is: " + redoStack.size());
        double[] tempArray = redoStack.pop();
        initialMinReal = tempArray[0];
        initialMaxReal = tempArray[1];
        initialMinImaginary = tempArray[2];
        initialMaxImaginary = tempArray[3];
        initialMaxIterations = (int) tempArray[4];
        defaultRadiusSquared = tempArray[5];
        max_iteration = (int) tempArray[6];
        colour = (int) tempArray[7];
        magnification = tempArray[8];

        update();

    }

    /**
     * a setter method for the controller to alter the max_iteration. The texts suitability is check before it arrives here.
     * @param text the value to be used for the max iteration
     */
    public void setMax(String text) {
        saveCurrentState();
        max_iteration = Integer.parseInt(text);

        update();
    }

    /**
     * Getter method for the max iterations.
     * 
     * @return a string of the max iteration number
     */
    public String getMax() {
        return String.valueOf(max_iteration);
    }

    /**
     * Getter method for the minimum real bound.
     * 
     * @return a string of the minimum real bound
     */
    public String getMinReal() {
        return String.valueOf(initialMinReal);
    }

    /**
     * Getter method to return the maximum real bound.
     * @return a string of the maximum real bound.
     */
    public String getMaxReal() {
        return String.valueOf(initialMaxReal);
    }

    /**
     * Getter method to return the minimum imaginary bound
     * 
     * @return a string value of the minimum imaginay bound
     */
    public String getMinImaginary() {
        return String.valueOf(initialMinImaginary);
    }

    /**
     * a getter method to return the maximum imaginary bound.
     * 
     * @return a string value of the maximum imaginay bound
     */

    public String getMaxImaginary() {
        return String.valueOf(initialMaxImaginary);
    }

    



    /**
     * Could help for pan!
     *     public void zoom(double mouseEnteredFromLeftX, double mouseEnteredfromLeftY, double mouseReleasedFromTopX, double mouseReleasedFromTopY) {
        
       double absoluteValueX =  Math.abs(initialMaxReal - initialMinReal);
       System.out.print("Absolute value x: " + absoluteValueX);
       double absoluteValueY =  Math.abs(initialMaxImaginary - initialMinImaginary);

       this.initialMinReal  += (mouseEnteredFromLeftX*absoluteValueX);
       System.out.println("INITIAL MIN REAL: " + initialMinReal);
       this.initialMaxReal += (mouseReleasedFromTopX*absoluteValueX);

       this.initialMinImaginary += (mouseEnteredfromLeftY*absoluteValueY);
       this.initialMaxImaginary += (mouseReleasedFromTopY*absoluteValueY);
        
    }
     * 
     */







    
}
