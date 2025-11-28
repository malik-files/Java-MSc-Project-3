package Model;

import java.awt.Color;
import java.awt.image.BufferedImage;
import java.beans.PropertyChangeListener;
import java.beans.PropertyEditorSupport;
import java.util.Stack;

public class MandelbrotModel {

    private PropertyEditorSupport notifier;

    private int[][] mandelbrotData;

    private MandelbrotCalculator calculator = new MandelbrotCalculator();

    private int yResolution = 800;
    private int xResolution = 800;
    private int max_iteration = 50;
    private double magnification = 0;
    private Stack<double[]> stackOfValues = new Stack<>(); 
    private Stack<double[]> redoStack = new Stack<>(); 
    private BufferedImage lastImg;
    
    private double initialMinReal = -2.0;
    private double initialMaxReal = 0.7;
    private double initialMinImaginary = -1.25;
    private double initialMaxImaginary = 1.25;
    private int initialMaxIterations = 50;
    private double defaultRadiusSquared = 4.0;

    private int colour = Color.BLACK.getRGB();

    /**
     * This is the public constructor
     */
    public MandelbrotModel() {
        this.notifier = new PropertyEditorSupport(this);
    }

    /** Register a listener so it will be notified of any changes. */
    public void addListener(PropertyChangeListener listener) {
        notifier.addPropertyChangeListener(listener);
    }

    /** Broadcast most recent change to all listeners */
    private void update() {
        ///
        notifier.firePropertyChange();
        //lastImg = getImage();

    }

    private void saveCurrentState() {
        double[] tempArray = {initialMinReal,initialMaxReal, initialMinImaginary, initialMaxImaginary, (double) initialMaxIterations, defaultRadiusSquared, (double) max_iteration, (double) colour, magnification};
        
        stackOfValues.push(tempArray);

    }

    private double[] returnCurrentState() {
        double[] tempArray = {initialMinReal,initialMaxReal, initialMinImaginary, initialMaxImaginary, (double) initialMaxIterations, defaultRadiusSquared, (double) max_iteration, (double) colour, magnification};
        
        return tempArray;

    }

    /**
     * Thhis method returns the needed mandelbrot set data
     * @return
     */

    public void calculateMandelbrot() {
        
        this.mandelbrotData = calculator.calcMandelbrotSet(xResolution, yResolution, initialMinReal,initialMaxReal, initialMinImaginary, initialMaxImaginary, initialMaxIterations, defaultRadiusSquared);
        
    }

    public void calculateMandelbrot(double initialMinReal, double initialMaxReal,double initialMinImaginary, double initialMaxImaginary, int initialMaxIterations, double defaultRadiusSquared) {
        
        this.mandelbrotData = calculator.calcMandelbrotSet(xResolution, yResolution, initialMinReal,initialMaxReal, initialMinImaginary, initialMaxImaginary, initialMaxIterations, defaultRadiusSquared);
        
    }

    public BufferedImage getImage() {
                /**
         * The code below was adapted form a stackOverflow post from Jool. Accessible at: https://stackoverflow.com/a/14860629
         * Last accessed: 27/11/2025 
         */
        
        System.out.println(max_iteration);
        calculateMandelbrot(initialMinReal,initialMaxReal, initialMinImaginary, initialMaxImaginary, max_iteration, defaultRadiusSquared);
        int width = xResolution;
        int height = yResolution;

        System.out.println(mandelbrotData);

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
    
    public void setColor(String color) {
        saveCurrentState();
        if (color.equals("red")) {
            colour = Color.RED.getRGB();
            System.out.println("rED VALUE" + colour);
        } else if (color.equals("blue")) {
            colour = Color.BLUE.getRGB();
            System.out.println("bLUE VALUE: " +colour);
        } else {
            colour = Color.BLACK.getRGB();
        }

        update();
    }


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
        
        update();   
    }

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


    public void calculateMagnifcation(int zoomArea) {
        if (magnification == (double) 0){
            magnification = ( (double) (xResolution * yResolution) / (double) zoomArea );

        } else{
            magnification = ((double) (xResolution * yResolution)/ (double) zoomArea ) * magnification;
        }
        
    }

    public double getMagnification(){
        return Math.round(magnification);
    }

    public void resetToPreviousState(){
        

        if (stackOfValues.isEmpty()){
            resetState();
        } else{
            redoStack.push(returnCurrentState());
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

        update();

    }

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

    public void setMax(String text) {
        saveCurrentState();
        max_iteration = Integer.parseInt(text);

        update();
    }

    public String getMax() {
        return String.valueOf(max_iteration);
    }

    public String getMinReal() {
        return String.valueOf(initialMinReal);
    }

    public String getMaxReal() {
        return String.valueOf(initialMaxReal);
    }

    public String getMinImaginary() {
        return String.valueOf(initialMinImaginary);
    }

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
