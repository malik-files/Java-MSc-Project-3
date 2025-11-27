package main;

import Controller.MandelbrotController;
import Model.MandelbrotModel;
import View.CalcGUIView;

public class MVCMain {

    public static void main(String[] args) {
        MandelbrotModel model = new MandelbrotModel();

        MandelbrotController controller = new MandelbrotController(model);

        //My Gui
        new CalcGUIView(model, controller);
    }
    
}
