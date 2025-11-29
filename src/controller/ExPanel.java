package controller;

import java.awt.Graphics;
import java.awt.image.BufferedImage;

import javax.swing.JPanel;

/**
 * This class is used solelt to draw the mandelbrot set by overrding JPanel's paint function.
 * 
 * @author 220034617
 * @version 1
 * @since 1
 */

public class ExPanel extends JPanel {
    private BufferedImage img;

    /**
     * This is the constructor for the object that will save the right image.
     * 
     * @param image the image to be rendered
     */
    public ExPanel(BufferedImage image) {
        img = image;
    }

    /**
     * An overriden function to draw a pink rectangle.
     * 
     * @params g is th eobject that will be drawn
     */
    @Override
    public void paint(Graphics g) {
        final int dimensionSize = 800;
        //This is the image drawn and it is the size of the window.
        g.drawImage(img, 0, 0, dimensionSize, dimensionSize, null);
    }
    
}
