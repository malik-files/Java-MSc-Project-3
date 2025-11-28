package Controller;

import java.awt.image.BufferedImage;

import Model.MandelbrotModel;


public class MandelbrotController {

    private MandelbrotModel model;

    public MandelbrotController( MandelbrotModel model) {
        this.model = model;
    }

    public void zoom(int mouseEnteredX, int mouseEnteredY, int mouseReleasedX, int mouseReleasedY) {
        double x1Frac = (double) mouseEnteredX/800.0;
        System.out.println("% from left: " + x1Frac);
        double y1Frac = (double) mouseEnteredY/800.0;
        double x2Frac = (double) mouseReleasedX/800.0;
        double y2Frac = (double) mouseReleasedY/800.0;


        int zoomArea = Math.abs(mouseReleasedX - mouseEnteredX) * Math.abs(mouseReleasedY - mouseEnteredY);
        model.calculateMagnifcation(zoomArea);
     
        model.zoom(x1Frac, y1Frac, x2Frac, y2Frac);
        
        
    }

    public void pan(double[] value) {

        model.pan(value[0], value[1]);


    }

    public ExPanel zoomEstimate(int mouseEnteredX, int mouseEnteredY, int width, int height ) {
        BufferedImage newImg = (model.getImage()).getSubimage(mouseEnteredX, mouseEnteredY, width, height);
        ExPanel exPanel = new ExPanel(newImg);
        return exPanel;
    }

    public void resetPreviousState() {
        model.resetToPreviousState();
       
    }

    public void resetState() {
        model.resetState();
    }

    public void redo(){
        model.redo();
    }

    public void changeMax(String text) {
        model.setMax(text);
    }

    public void setColor(String colour) {
        model.setColor(colour);
    }

    
}
