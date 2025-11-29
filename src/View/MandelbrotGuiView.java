package View;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.awt.image.BufferedImage;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.LayoutManager;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;
import javax.swing.*;

import Controller.DrawSquare;
import Controller.ExPanel;
import Controller.MandelbrotController;
import Model.MandelbrotModel;

/**
 * A class to creeate a GUI for the mandelbrot explorer model.
 * 
 * @author 220034617
 * @version 1
 * @since 1
 */


public class MandelbrotGuiView implements PropertyChangeListener, ActionListener, MouseListener, MouseMotionListener{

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
    private JButton saveImageButton = new JButton("Export");
    private JButton enterValuesButton;
    private JTextField valueField;
    private Graphics mandelbrotSetViewing;
    private BufferedImage[] images;
    private JLabel zoomLabel;
    private JLabel maxIteration;
    private JLabel intMinImaginaryLabel;
    private JLabel intMaxImaginaryLabel;
    private JLabel intMinRealLabel;
    private JLabel intMaxRealLabel;
    private JTextField intMinImaginaryTextField;
    private JTextField intMaxImaginaryTextField;
    private JTextField intMinRealTextField;
    private JTextField intMaxRealTextField;
    
    private ExPanel exPanel;
    private DrawSquare drawSquare;

    private int mouseClickedInSceneX;
    private int mouseClickedInSceneY;
    private int mouseReleasedX;
    private int mouseReleasedY;



    /**
     * This is the contructor for a new GUI.
     * 
     * @param model this is the model in the MVC with the back-end code that affets the GUI
     * @param controller this is the controller in th eMVC and interacts with the model
     */
    public MandelbrotGuiView(MandelbrotModel model, MandelbrotController controller) {
        this.model = model;
        this.controller = controller;

        
        // create frame for view of set and control buttons
        mainFrame = new JFrame("Mandelbrot Set Explorer");
       
        mainFrame.addMouseListener(this);
        mainFrame.addMouseMotionListener(this);
        mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        mainFrame.setSize(DEFAULT_FRAME_WIDTH, DEFAULT_FRAME_HEIGHT); // set frame size
        mainFrame.setVisible(true); // display frame

        setView = new JPanel();
        setEntries = new JPanel();


        LayoutManager overlay = new OverlayLayout(setView);
        setView.setLayout(overlay); // this is so the elements go on top of each other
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
     * This private method will be used to view the drawn mandelbrot set .
     */
    private void addViewElements(Graphics g) {


        exPanel = new ExPanel(model.getImage());
        exPanel.setPreferredSize(new Dimension(DEFAULT_FRAME_WIDTH, DEFAULT_FRAME_HEIGHT));
        
        zoomLabel = new JLabel("Zoom Estimation");

        /*
        This section of code was adapted from a stackoverflow post from VGR on "How to make a border fit a jlabel" on 03/10/2016. 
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
     * Adds the elements i.e. buttons and textfields to chnage thew mandelbrot set for the control JPanel.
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

    /**
     * Adds the elements to the entry Jpanel
     */
    private void addEntryElements() {
        intMinRealLabel = new JLabel("Min Real");
        intMinRealTextField = new JTextField(10);
        intMaxRealLabel = new JLabel("Max real");
        intMaxRealTextField = new JTextField(10);
        intMinImaginaryLabel = new JLabel("Min Imaginary");
        intMinImaginaryTextField = new JTextField(10);
        intMaxImaginaryLabel = new JLabel("Max Imaginary");
        intMaxImaginaryTextField = new JTextField(10);

        updateTextFields();
        
        enterValuesButton = new JButton("Calculate");
        saveImageButton = new JButton("Export Image");
        /* 
        setEntries.add(intMinRealLabel);
        setEntries.add(intMinRealTextField);
        setEntries.add(intMaxRealLabel);
        setEntries.add(intMaxRealTextField);
        setEntries.add(intMinImaginaryLabel);
        setEntries.add(intMinImaginaryTextField);
        setEntries.add(intMaxImaginaryLabel);
        setEntries.add(intMaxImaginaryTextField);
        setEntries.add(enterValuesButton);
        */
        setEntries.add(saveImageButton);        
    }

    /** 
     * Adds an action listener to each defined button.
     * @param al
     */

    public void addActionListenerForButtons(ActionListener al) {
        zoomEstimateButton.addActionListener(al);
        undoButton.addActionListener(al);
        resetButton.addActionListener(al);
        redoButton.addActionListener(al);
        alterButton.addActionListener(al);
        blueButton.addActionListener(al);
        redButton.addActionListener(al);
        blackButton.addActionListener(al);
        saveImageButton.addActionListener(al);
        enterValuesButton.addActionListener(al);
    }
       

  

     
    
    /** Displays a new updated scene i.e the new mandelbrot ste the right parameters. Called by model whenever a value updates. 
     * 
     * @param event the event information passed from model
    */

    
    public void propertyChange(PropertyChangeEvent event) {
        // event has the new value written into it
        
        
        SwingUtilities.invokeLater(
                new Runnable() {
                    public void run() {
                        drawScene();
                    }
                }); 
    }

    /** 
     * Checks the source of an action event (button pressed) and performs the appropriate action based on the button.
     * @param e a action event object
     */
   
    public void actionPerformed(ActionEvent e) {
        
        if (e.getSource() == blueButton) {

            System.out.println("blue selected");
            controller.setColor("blue");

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

        } else if (e.getSource() == saveImageButton) {
            //Creates the image and if there is an issue produces a dialogue box to inform the user.
            try {

                //get the image 
                BufferedImage imageForSaving = model.getImage();
                File outputFile = new File("savedCS5001-p3Image.png");
                ImageIO.write(imageForSaving,"png", outputFile);

            } catch (IOException i) {

                JOptionPane.showMessageDialog(mainFrame, "There was an issue saving your image and an IOException was thrown.", "Image Saving Issue", JOptionPane.ERROR_MESSAGE);
            }
        } else if (e.getSource() == alterButton) {

            try {

                Integer.parseInt(valueField.getText());
                controller.changeMax(valueField.getText());

            } catch (Exception v){

                //catches an exception if an unexceptable value is entered for Max Iterations and returns a message box to let the user know thsis
                valueField.setText(model.getMax());
                setControls.revalidate();
                setControls.repaint();
                JOptionPane.showMessageDialog(mainFrame, "Please enter an integer", "Max Iteration Warning", JOptionPane.WARNING_MESSAGE);

            } 
            
        } 
    

    }


    /** 
     * This keeps tracks of clicks that will be used as the point for the direction and distance of a pan.
     * @param e
     */
    @Override
    public void mouseClicked(MouseEvent e) {
        //mouseClickedInScene variables are updated from mousePressed() so no need to update here too.

        //The calculation below is getting the point in the scene relative to the centre of the 800 x 800 scene.
        double[] vectorValue = {(double) (mouseClickedInSceneX - 400)/400, (double) (mouseReleasedY - 400)/400};
        controller.pan(vectorValue);
    }
    /** 
     * This keeps track of where the mouse is initially clicked and not released yet. 
     * 
     *
     * @param e
     */
    @Override
    public void mousePressed(MouseEvent e) {
        mouseClickedInSceneX = e.getX();
        mouseClickedInSceneY = e.getY();
        
    }


    /** 
     * Tracks where a mouse is released. This is used to keep track of where the zoom selection area ends and so where to have the zoom.
     * @param e
     */
    @Override
    public void mouseReleased(MouseEvent e) {
        
        mouseReleasedX = e.getX();
        mouseReleasedY = e.getY();
        
        //This condition is to disway clicks from becoming tiny zooms as there was an earlier bug.
        if (!(mouseClickedInSceneX == mouseReleasedX && mouseReleasedY == mouseClickedInSceneY)) {
            controller.zoom(mouseClickedInSceneX, mouseClickedInSceneY, mouseReleasedX, mouseReleasedY);
        }


        
    }
    /** 
     * A required method from the MouseAction interface that is not implemented here fully. It tracks where a mouse enters the scene.
     * 
     * @param e a mouse event object
     */
    @Override
    public void mouseEntered(MouseEvent e) {
      
    }
    /** 
     * A reuqired method from MouseAction interface that is not implemented here fully.
     * @param e a mouse event object
     */
    @Override
    public void mouseExited(MouseEvent e) {
        
        
    }
    /** 
     * This tracks the mouse dragging. It is used to help draw the selection area rectangle for a zoom.
     * 
     * @param e a mouse event object
     */
    @Override
    public void mouseDragged(MouseEvent e) {
        int mouseDraggedX = e.getX();
        int mouseDraggedY = e.getY();

        //calls draw square to dynamically draw the rectangle zoom selection area
        drawSquare = new DrawSquare(mouseClickedInSceneX, mouseClickedInSceneY, mouseDraggedX, mouseDraggedY);
        
        drawSquareInScene();

    }

    /** 
     * This tracks the data of a mouse moving. It is required for MouseListener Interface.
     * 
     * @param e a mouse event
     */
    @Override
    public void mouseMoved(MouseEvent e) {
        
    }

    /**
     * This is a version of drawScene() that allows the user to draw a rectangle over the selcted area.
     */
    private void drawSquareInScene() {

        setView.removeAll();
        ExPanel exPanel = new ExPanel(model.getImage());
        exPanel.setPreferredSize(new Dimension(DEFAULT_FRAME_WIDTH, DEFAULT_FRAME_HEIGHT));
        setView.add(drawSquare);
        setView.add(zoomLabel);
        setView.add(exPanel);
        zoomLabel.setText("zoom estimation: x" + model.getMagnification());
        valueField.setText(model.getMax());
       

        /*
        The following code was adapted from this stack overflow question from nullpointer on 14/01/2019. 
        Available: https://stackoverflow.com/q/54184898 Last Accessed: 28/11/2025.
        */
        ///////start of adapted code///////
        //this revalidates the content hierarchy up to the nearest root. 
        //Author: Oracle Source: https://docs.oracle.com/javase/8/docs/api/java/awt/Component.html#revalidate-- Last accessed: 28/11/2025
        setView.revalidate(); 
        setView.repaint();

        /////end of adapted code/////////
    }

    /**
     *  Redraws the gui view with the accurate value of the mandelbrot set.
     * 
     */
    
    private void drawScene() {

        setView.removeAll(); // clears the view containing the mandelbrot set
        ExPanel exPanel = new ExPanel(model.getImage());
        exPanel.setPreferredSize(new Dimension(DEFAULT_FRAME_WIDTH, DEFAULT_FRAME_HEIGHT));
        setView.add(zoomLabel);
        zoomLabel.setText("zoom estimation: x" + model.getMagnification());
        setView.add(exPanel);
        System.out.println(model.getMagnification());

        updateTextFields();

        /*
        The following code was adapted from this stack overflow question from nullpointer on 14/01/2019. 
        Available: https://stackoverflow.com/q/54184898 Last Accessed: 28/11/2025.
        */
        ///////start of adapted code///////
        setView.revalidate(); //this revalidates the content hierarchy up to the nearest root. source: https://docs.oracle.com/javase/8/docs/api/java/awt/Component.html#revalidate-- Lact accessed: 12/11/2025
        setView.repaint();
        setControls.revalidate();
        setControls.repaint();
        setEntries.revalidate();
        setEntries.repaint();
        ///////end of adapted code///////
        
    }


    /*
    *Updates all the text field in the GUI with their current value in the method.
    */

    private void updateTextFields() {
        valueField.setText(model.getMax());
        /* 
        //These lines of code include the code to update the parametrs text fields
        intMaxImaginaryTextField.setText(model.getMaxImaginary());
        intMinImaginaryTextField.setText(model.getMinImaginary());
        intMinRealTextField.setText(model.getMinReal());
        intMaxRealTextField.setText(model.getMaxReal());
        */
    }
    
}
