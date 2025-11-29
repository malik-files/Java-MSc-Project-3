package Controller;

import java.awt.Color;
import java.awt.Graphics;

import javax.swing.JPanel;

/**
 * This class is soleley to override the paint method and draw a zoom area square.
 * 
 * @author 220034617
 * 
 * @version 1
 * @since 1
 */
public class DrawSquare extends JPanel {
    private int x_1;
    private int y_1;
    private int x;
    private int y;

    /**
     * The constructor which initialised the values for the rectangle.
     * 
     * @param mouseEnteredX the starting x-axis value of the rectangle
     * @param mouseEnteredY the starting y-axis value of the rectangle
     * @param movementX the bottom right x-axis value of the recatngle
     * @param movementY the bottom right y-axis value of the recatngle
     */
    public DrawSquare(int mouseEnteredX, int mouseEnteredY, int movementX, int movementY) {
        
        this.x_1 = mouseEnteredX;
        this.y_1 = mouseEnteredY;
        this.x = movementX;
        this.y = movementY;
    }

    /**
     * An overriden function to draw a pink rectangle.
     * 
     * @params g is th eobject that will be drawn
     */
    @Override
    public void paint(Graphics g) {
        //System.out.println(img.getHeight());
        //System.out.println(img.getWidth());
        g.setColor(Color.PINK);
        g.drawRect(x_1,y_1,x-x_1,y-y_1);
    }
    
}
