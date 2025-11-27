package Controller;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

import javax.swing.JPanel;

public class DrawSquare extends JPanel {
    private int x_1;
    private int y_1;
    private int x;
    private int y;

    public DrawSquare(int mouseEnteredX, int mouseEnteredY, int mouseReleasedX, int mouseReleasedY) {
        
        this.x_1 = mouseEnteredX;
        this.y_1 = mouseEnteredY;
        this.x = mouseReleasedX;
        this.y = mouseReleasedY;
    }


    @Override
    public void paint(Graphics g) {
        //System.out.println(img.getHeight());
        //System.out.println(img.getWidth());
        g.setColor(Color.PINK);
        g.drawRect(x_1,y_1,x-x_1,y-y_1);
    }
    
}
