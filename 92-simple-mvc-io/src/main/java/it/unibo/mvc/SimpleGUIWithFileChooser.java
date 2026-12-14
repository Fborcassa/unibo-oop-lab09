package it.unibo.mvc;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Toolkit;

import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

/**
 * A very simple program using a graphical interface.
 * 
 */
public final class SimpleGUIWithFileChooser{
    private final JFrame frame = new JFrame("Simplest GUI ever but with file chooser");
    private static final int PROPORTION = 2;

    private SimpleGUIWithFileChooser(Controller controller){
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        final JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        frame.add(panel);
        final JPanel upperpanel = new JPanel();
        upperpanel.setLayout(new BorderLayout());
        panel.add(upperpanel, BorderLayout.NORTH);
        final JTextField textfield = new JTextField();
        textfield.setText(controller.getCurrentFile().getAbsolutePath());
        textfield.setEditable(false);
        //TODO textfield show current file ????
        upperpanel.add(textfield, BorderLayout.CENTER);
        final JButton browsebutton = new JButton("Browse...");
        upperpanel.add(browsebutton, BorderLayout.LINE_END);
        browsebutton.addActionListener((e) -> {
            JFileChooser fc = new JFileChooser();
            switch (fc.showSaveDialog(browsebutton)) {
                case JFileChooser.APPROVE_OPTION:
                    controller.setCurrentFile(fc.getSelectedFile());
                    textfield.setText(controller.getCurrentFile().getAbsolutePath());
                    break;

                case JFileChooser.CANCEL_OPTION:
                    break;
            
                default:
                    JOptionPane.showMessageDialog(browsebutton, "an error has occurred");
                    break;
            }
        });

        

    }

    public static void main(String args[]){
        final SimpleGUIWithFileChooser myGui = new SimpleGUIWithFileChooser(new Controller());
        myGui.display();
    }

    //TODO fix copy-paste in display and main

    private void display() {
        final Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();
        final int sw = (int) screen.getWidth();
        final int sh = (int) screen.getHeight();

        frame.setSize(sw / PROPORTION, sh / PROPORTION);
        frame.setLocationByPlatform(true);
        //frame.pack vabbè

        frame.setVisible(true);
    }
}
