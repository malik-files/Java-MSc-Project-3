package controller;

import java.awt.image.BufferedImage;

import model.MandelbrotModel;

/**
 * This class is used to create a a controller object that will interact with both the model and the view.
 * 
 * @author 220034617
 * @version 1
 * @since 1
 */

public class MandelbrotController {

    private MandelbrotModel model;

    /**
     * Constructor that sets the model in the instance.
     * @param model the MandelbrotModel object to be interacted with
     */

    public MandelbrotController(MandelbrotModel model) {
        this.model = model;
    }

    /** 
     * Calculates the decimal values of how far in the points of the rectangle are
     * and uses that to calculate the zoom area as well as calls the the model zoom to do the new calculation.
     * 
     * @param mouseEnteredX where the rectangle starts in the x-axis
     * @param mouseEnteredY where the rectangle starts in the y-axis
     * @param mouseReleasedX where the rectangle ends in the x-axis
     * @param mouseReleasedY where the rectangle ends in the y-axis
     */
    public void zoom(int mouseEnteredX, int mouseEnteredY, int mouseReleasedX, int mouseReleasedY) {
        // calculates how in the points are in terms of a decimal
        final double resolutionSize = 800.0;
        double x1Frac = (double) mouseEnteredX / resolutionSize;
        double y1Frac = (double) mouseEnteredY / resolutionSize;
        double x2Frac = (double) mouseReleasedX / resolutionSize;
        double y2Frac = (double) mouseReleasedY / resolutionSize;


        int zoomArea = Math.abs(mouseReleasedX - mouseEnteredX) * Math.abs(mouseReleasedY - mouseEnteredY);
        model.calculateMagnifcation(zoomArea);
        model.zoom(x1Frac, y1Frac, x2Frac, y2Frac);  
    }

    /** 
     * Calls the model's pan function using the coordinates of the click made.
     * 
     * @param value the (x,y) coordinates of the mouse click.
     */
    public void pan(double[] value) {

        model.pan(value[0], value[1]);


    }

    /** 
     * Creates a buffered image that would be used to provide an estimate the zoomed in image if needed.
     * 
     * @param mouseEnteredX the x-coordinate of the zoom
     * @param mouseEnteredY the y-coordinate of the zoom
     * @param width width of the zoom
     * @param height height of the zoom
     * @return ExPanel
     */
    public ExPanel zoomEstimate(int mouseEnteredX, int mouseEnteredY, int width, int height) {
        BufferedImage newImg = (model.getImage()).getSubimage(mouseEnteredX, mouseEnteredY, width, height);
        ExPanel exPanel = new ExPanel(newImg);
        return exPanel;
    }

    /**
     * Calls the model's undo function.
     */

    public void resetPreviousState() {
        model.resetToPreviousState();
    }

    /**
     * Resets the model to the starting state by calling model's rest function.
     */
    public void resetState() {
        model.resetState();
    }

    /**
     * Redoes the action after an undo.
     */

    public void redo() {
        model.redo();
    }

    /** 
     * Sets the max iteration in the model.
     * 
     * @param text a number value for max iteration
     */
    public void changeMax(String text) {
        model.setMax(text);
    }

    /** 
     * Chnages rhe colour of the mandelbroat set to either blue or red or black.
     * 
     * @param colour the name of the colour
     */
    public void setColor(String colour) {
        model.setColor(colour);
    }
}
