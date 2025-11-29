package main;

import controller.MandelbrotController;
import model.MandelbrotModel;
import view.MandelbrotGuiView;

/**
 * Main class to make the model, view and controller.
 * 
 * @author 220034617
 * @version 1
 * @since 1
 */
public class MVCMain {

    /**
     *  The main method to create GUI.
     * @param args
     */

    public static void main(String[] args) {
        MandelbrotModel model = new MandelbrotModel();

        MandelbrotController controller = new MandelbrotController(model);

        //My Gui
        new MandelbrotGuiView(model, controller);
    }
    
}
