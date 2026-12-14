package it.unibo.mvc;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextArea;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Toolkit;
import java.io.FileNotFoundException;

/**
 * A very simple program using a graphical interface.
 * 
 */
public final class SimpleGUI {

    private final JFrame frame = new JFrame("Simplest GUI ever");
    private static final int PROPORTION = 2;

    public static void main(String args[]){
        final SimpleGUI myGui = new SimpleGUI(new Controller());
        myGui.display();
    }

    private SimpleGUI(Controller controller){
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        final JPanel panel = new JPanel();
        final JTextArea textarea = new JTextArea();
        panel.setLayout(new BorderLayout());
        final JButton button = new JButton("SAVE");
        button.addActionListener( e -> {
            try {
                controller.writeOnFile(textarea.getText());
            } catch (FileNotFoundException e1) {
                IO.println("file not found");
            }
        });

        //GUI assemble
        panel.add(textarea, BorderLayout.CENTER);
        panel.add(button, BorderLayout.SOUTH);
        frame.setContentPane(panel);

        //frame dimensions
        final Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();
        final int sw = (int) screen.getWidth();
        final int sh = (int) screen.getHeight();

        frame.setSize(sw / PROPORTION, sh / PROPORTION);
        frame.setLocationByPlatform(true);
    }

    private void display() {
        frame.setVisible(true);
    }

}
