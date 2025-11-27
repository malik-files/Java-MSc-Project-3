package Controller;

import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

import javax.swing.JPanel;

public class ExPanel extends JPanel {
    private BufferedImage img;
    private int x;
    private int y;

    public ExPanel(BufferedImage image, int placeholder, int x, int y ) {
        img = image;
        this.x = x;
        this.y = y;
    }

    @Override
    public void paint(Graphics g) {
        System.out.println(img.getHeight());
        System.out.println(img.getWidth());

        g.drawImage(img, 0, 0, img.getWidth(), img.getHeight(), null);
    }
    
}
