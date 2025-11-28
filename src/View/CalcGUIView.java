package View;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.awt.image.BufferedImage;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.LayoutManager;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;

import javax.swing.*;

import Controller.DrawSquare;
import Controller.ExPanel;
import Controller.MandelbrotController;
import Model.MandelbrotModel;

public class CalcGUIView implements PropertyChangeListener, ActionListener, MouseListener, MouseMotionListener{

    private MandelbrotModel model;
    private MandelbrotController controller;
    

    private JFrame mainFrame;
    private JPanel setView;
    private JPanel setControls;
    private JPanel setEntries;

    private static int DEFAULT_FRAME_WIDTH = 800;
    private static int DEFAULT_FRAME_HEIGHT = 800;

    protected static String ESTIMATE_ZOOM = "Zoom Estimate";
    protected static String BUTTON_UNDO = "Undo";
    protected static String BUTTON_RESET = "Reset";
    protected static String BUTTON_REDO = "Redo";
    protected static String BUTTON_ALTER = "ALTER";

    private JRadioButton zoomEstimateButton;
    private JButton blueButton;
    private JButton redButton;
    private JButton blackButton;
    private JButton undoButton;
    private JButton resetButton;
    private JButton redoButton;
    private JButton alterButton;
    private JTextField valueField;
    private Graphics mandelbrotSetViewing;
    private BufferedImage[] images;
    private JLabel zoomLabel;
    private JLabel maxIteration;
    
    private ExPanel exPanel;
    private DrawSquare drawSquare;

    private int mouseEnteredX;
    private int mouseEnteredY;
    private int mouseReleasedX;
    private int mouseReleasedY;

    public CalcGUIView(MandelbrotModel model, MandelbrotController controller) {
        this.model = model;
        this.controller = controller;

        //FlowLayout layout = new FlowLayout();
        // create frame for view of sheep and control buttons
        mainFrame = new JFrame("Mandelbrot Set Explorer");
        //mainFrame.setLayout(layout);
        mainFrame.addMouseListener(this);
        mainFrame.addMouseMotionListener(this);
        mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        mainFrame.setSize(DEFAULT_FRAME_WIDTH, DEFAULT_FRAME_HEIGHT); // set frame size
        mainFrame.setVisible(true); // display frame

        setView = new JPanel();
        setEntries = new JPanel();


        LayoutManager overlay = new OverlayLayout(setView);
        setView.setLayout(overlay);
        setView.setPreferredSize(new Dimension(DEFAULT_FRAME_WIDTH, DEFAULT_FRAME_HEIGHT));
        setControls = new JPanel();

        


        // add grid to side of frame
        mainFrame.getContentPane().add(setView, BorderLayout.CENTER);

        // add buttons to top of frame
        mainFrame.getContentPane().add(setControls, BorderLayout.NORTH);
        
        //add entry value boxes
        mainFrame.getContentPane().add(setEntries, BorderLayout.SOUTH);
        


        addControlElements();
        addViewElements(mandelbrotSetViewing);
        addEntryElements();


        // Add the GUI as a listener for the GUI buttons and observer of model updates
        addActionListenerForButtons(this);
        
       

        model.addListener(this);


        mainFrame.paintAll(mainFrame.getGraphics());
        mainFrame.pack();
    }
    /**
     * This private method will be used to draw the mandelbrot set 
     */
    private void addViewElements(Graphics g) {
        //mandelbrotSetViewing = new Graphics2D();
        int x = 0; //this is s aplaceholder
        int y = 0; //thuis is a placeholder

        exPanel = new ExPanel(model.getImage());
        exPanel.setPreferredSize(new Dimension(DEFAULT_FRAME_WIDTH, DEFAULT_FRAME_HEIGHT));
        
        zoomLabel = new JLabel("Zoom Estimation");

        /*
        This section of code was adapted from a stackoverflow post from VGR on "How to make a bprder fit a jlabel" on 03/10/2016. 
        Available: https://stackoverflow.com/a/39832727
        Last accesed online on 28/11/2025
        */
        ////start of adapted code//////////
        zoomLabel.setBackground(Color.GRAY);
        zoomLabel.setForeground(Color.YELLOW);
        zoomLabel.setBorder(BorderFactory.createLineBorder(Color.GRAY,1));
        ///////////end of adapted/////////
        zoomLabel.setOpaque(true);
        setView.add(zoomLabel);
        setView.add(exPanel);

        
    }

    /**
     * This private method will be used for the buttons to control the set
     */

    private void addControlElements() {
        zoomEstimateButton = new JRadioButton(ESTIMATE_ZOOM);
        undoButton = new JButton(BUTTON_UNDO);
        resetButton = new JButton(BUTTON_RESET);
        redoButton = new JButton(BUTTON_REDO);
        alterButton = new JButton(BUTTON_ALTER);
        maxIteration = new JLabel("Max Iterations");
        valueField = new JTextField(10);
        valueField.setText(model.getMax());
        blueButton = new JButton("Blue");
        redButton = new JButton("Red");
        blackButton = new JButton("Black");
        
        //setControls.add(zoomEstimateButton);
        setControls.add(blueButton);
        setControls.add(redButton);
        setControls.add(blackButton);
        setControls.add(undoButton);
        setControls.add(resetButton);
        setControls.add(redoButton);
        setControls.add(maxIteration);
        setControls.add(valueField);
        setControls.add(alterButton);
    }


    private void addEntryElements() {

    }

    public void addActionListenerForButtons(ActionListener al) {
        zoomEstimateButton.addActionListener(al);
        undoButton.addActionListener(al);
        resetButton.addActionListener(al);
        redoButton.addActionListener(al);
        alterButton.addActionListener(al);
        blueButton.addActionListener(al);
        redButton.addActionListener(al);
        blackButton.addActionListener(al);
    }
       

  

     
    
    /** Displays new total. Called by model whenever a value updates. */

    
    public void propertyChange(PropertyChangeEvent event) {
        // event has the new value written into it
        
        
        SwingUtilities.invokeLater(
                new Runnable() {
                    public void run() {
                        drawScene();
                    }
                }); 
    }

    // Could have instantiated separate ActionListeners (in anonymous inner classes)
    // for each button. This shows an alternative in which we use a single listener
    // and check the source of the event to decide what to do
    public void actionPerformed(ActionEvent e) {
        
        if (e.getSource() == blueButton) {
            System.out.println("blue selected");
            controller.setColor("blue");
            //ExPanel newIMAGE = controller.zoomEstimate(mouseEnteredX, mouseEnteredY, mouseReleasedX - mouseEnteredX, mouseReleasedY - mouseEnteredY );
            //newIMAGE.setPreferredSize(new Dimension(350,350));

        } else if (e.getSource() == redButton) {
            controller.setColor("red");
        } else if (e.getSource() == blackButton) {
            controller.setColor("black");
        } else if (e.getSource() == undoButton) {
            controller.resetPreviousState();
        } else if (e.getSource() == resetButton) {
            controller.resetState();
        } else if (e.getSource() == redoButton) {
            controller.redo();
        } else if (e.getSource() == alterButton) {
            try {
                Integer.parseInt(valueField.getText());
                controller.changeMax(valueField.getText());
            } catch (Exception v){
                //catches an exception if an unexceptable value is entered for Max Iterations and returns a message boc to let the user know thsi
                valueField.setText(model.getMax());
                setControls.revalidate();
                setControls.repaint();
                JOptionPane.showMessageDialog(mainFrame, "Please enter an integer", "Max Iteration Warning", JOptionPane.WARNING_MESSAGE);
            } 
            
        } 
    

    }


    @Override
    public void mouseClicked(MouseEvent e) {
        
    }
    @Override
    public void mousePressed(MouseEvent e) {
        mouseEnteredX = e.getX();
        mouseEnteredY = e.getY();

        System.out.println("Mouse pressed: " + e.getX() + " " + e.getY());
        
    }

    private double distanceAwayFromLeftX;
    private double distanceAwayFromRightX;
    private double distanceAwayFromRightY;
    private double distanceAwayFromLeftY;
    private int[] coordinates;

    @Override
    public void mouseReleased(MouseEvent e) {
        
        mouseReleasedX = e.getX();
        mouseReleasedY = e.getY();



        System.out.println("Mouse released: " + e.getX() + " " + e.getY());
        
        
        
        //BufferedImage newImg = (model.getImage()).getSubimage(mouseEnteredX, mouseEnteredY, mouseReleasedX - mouseEnteredX, mouseReleasedY - mouseEnteredY );
        //setView.removeAll();
        if (mouseEnteredX == mouseReleasedX && mouseReleasedY == mouseEnteredY) {
            double[] vectorValue = {(double) (mouseEnteredX - 400)/400, (double) (mouseReleasedY - 400)/400};
            controller.pan(vectorValue);

        } else{
            controller.zoom(mouseEnteredX, mouseEnteredY, mouseReleasedX, mouseReleasedY);
        }

        /* 
        ExPanel exPanel = new ExPanel(model.getImage());
        exPanel.setPreferredSize(new Dimension(DEFAULT_FRAME_WIDTH, DEFAULT_FRAME_HEIGHT));
        zoomLabel.setText("zoom estimation: " + model.getMagnification());
        System.out.println(model.getMagnification());
        setView.add(exPanel);
        setView.add(zoomLabel);
        //ExPanel exPanel = new ExPanel(newImg);
        mainFrame.repaint();

        */

        
    }
    @Override
    public void mouseEntered(MouseEvent e) {
      
    }
    @Override
    public void mouseExited(MouseEvent e) {
        
        
    }
    @Override
    public void mouseDragged(MouseEvent e) {
        int mouseDraggedX = e.getX();
        int mouseDraggedY = e.getY();

        drawSquare = new DrawSquare(mouseEnteredX, mouseEnteredX, mouseDraggedX, mouseDraggedY);
        
        drawSquareInScene();

    }

    @Override
    public void mouseMoved(MouseEvent e) {
        
    }

    private void drawSquareInScene() {

        setView.removeAll();
        System.out.println("we're in property change");
        ExPanel exPanel = new ExPanel(model.getImage());
        exPanel.setPreferredSize(new Dimension(DEFAULT_FRAME_WIDTH, DEFAULT_FRAME_HEIGHT));
        setView.add(drawSquare);
        setView.add(zoomLabel);
        setView.add(exPanel);
        zoomLabel.setText("zoom estimation: x" + model.getMagnification());
        System.out.println(model.getMagnification());

        valueField.setText(model.getMax());
        //might need to readd expanel to setView
        //totalField.setText("" + newTotal);  // we could have used model.getTotal() instead

        /*
        The following code was adapted from this stack overflow question from nullpointer on 14/01/2019. 
        Available: https://stackoverflow.com/q/54184898 Last Accessed: 28/11/2025.
        */
        ///////start of adapted code///////
        setView.revalidate(); //this revalidates the content hierarchy up to the nearest root. source: https://docs.oracle.com/javase/8/docs/api/java/awt/Component.html#revalidate-- Lact accessed: 12/11/2025
        setView.repaint();

        
    }
    
    public void drawScene() {

        setView.removeAll();
        System.out.println("we're in property change");
        ExPanel exPanel = new ExPanel(model.getImage());
        exPanel.setPreferredSize(new Dimension(DEFAULT_FRAME_WIDTH, DEFAULT_FRAME_HEIGHT));
        
        if (model.getMagnification() >= 0.0){
            setView.add(zoomLabel);
            zoomLabel.setText("zoom estimation: x" + model.getMagnification());
        }
        
        setView.add(exPanel);
        
        System.out.println(model.getMagnification());

        valueField.setText(model.getMax());
        //might need to readd expanel to setView
        //totalField.setText("" + newTotal);  // we could have used model.getTotal() instead

        /*
        The following code was adapted from this stack overflow question from nullpointer on 14/01/2019. 
        Available: https://stackoverflow.com/q/54184898 Last Accessed: 28/11/2025.
        */
        ///////start of adapted code///////
        setView.revalidate(); //this revalidates the content hierarchy up to the nearest root. source: https://docs.oracle.com/javase/8/docs/api/java/awt/Component.html#revalidate-- Lact accessed: 12/11/2025
        setView.repaint();
        setControls.revalidate();
        setControls.repaint();
        ///////end of adapted code///////
        /// 
    }
    
}
