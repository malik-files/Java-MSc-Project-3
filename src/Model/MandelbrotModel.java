package Model;

import java.awt.Color;
import java.awt.image.BufferedImage;
import java.beans.PropertyChangeListener;
import java.beans.PropertyEditorSupport;

public class MandelbrotModel {

    private PropertyEditorSupport notifier;

    private int[][] mandelbrotData;

    private MandelbrotCalculator calculator = new MandelbrotCalculator();

    private int yResolution = 800;
    private int xResolution = 800;
    private int max_iteration = 50;

    private double initialMinReal = -2.0;
    private double initialMaxReal = 0.7;
    private double initialMinImaginary = -1.25;
    private double initialMaxImaginary = 1.25;
    private int initialMaxIterations = 50;
    private double defaultRadiusSquared = 4.0;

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
        
    }

    /**
     * Thhis method returns the needed mandelbrot set data
     * @return
     */

    public void calculateMandelbrot() {
        
        this.mandelbrotData = calculator.calcMandelbrotSet(xResolution, yResolution, initialMinReal,initialMaxReal, initialMinImaginary, initialMaxImaginary, initialMaxIterations, defaultRadiusSquared);
        
    }

    
    
    public BufferedImage getImage() {

        /**
         * The code below was adapted form a stackOverflow post from Jool. Accessible at: https://stackoverflow.com/a/14860629
         * Last accessed: 27/11/2025 
         */

        calculateMandelbrot();
        int width = xResolution;
        int height = yResolution;

        System.out.println(mandelbrotData);

        //////////start of adapted code/////////
        BufferedImage img = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);

        for (int row = 0; row < height; row++) {
            for (int column = 0; column < width; column++){
                if (mandelbrotData[row][column] >= max_iteration){ 
                    img.setRGB(column, row, Color.BLACK.getRGB());
                } else{
                    img.setRGB(column, row, Color.WHITE.getRGB());
                    }
                }     
        }
        //////////end of adapted code//////////////
        return img;
    }







    
}
