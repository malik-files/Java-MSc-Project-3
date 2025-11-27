package Controller;

import Model.MandelbrotModel;


public class MandelbrotController {

    private MandelbrotModel model;

    public MandelbrotController( MandelbrotModel model) {
        this.model = model;
    }

    public void zoom(int mouseEnteredX, int mouseEnteredY, int mouseReleasedX, int mouseReleasedY) {
        double mouseEnteredFromLeftX = (double) mouseEnteredX/800.0;
        System.out.println("% from left: " +mouseEnteredFromLeftX);
        double mouseEnteredfromLeftY = (double) mouseEnteredY/800.0;
        double mouseReleasedFromTopX = (double) mouseReleasedX/800.0;
        double mouseReleasedFromTopY = (double) mouseReleasedY/800.0;
        model.zoom(mouseEnteredFromLeftX, mouseEnteredfromLeftY, mouseReleasedFromTopX, mouseReleasedFromTopY);
    }

    public void pan(double[] value) {

        model.pan(value[0], value[1]);


    }

    
}
