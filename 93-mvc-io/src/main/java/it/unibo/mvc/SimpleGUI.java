package it.unibo.mvc;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JTextField;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Toolkit;

/**
 * A very simple program using a graphical interface.
 *
 */
public final class SimpleGUI {

    private final JFrame frame = new JFrame("GUI with MVC");
    private final JPanel canvas = new JPanel();

    private final static String PRINT = "Print";
    private final static String SHOW_HISTORY = "Show History";

    public SimpleGUI(final Controller controller){
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        canvas.setLayout(new BorderLayout());
        final JTextField textfield = new JTextField();
        final JTextArea textarea = new JTextArea();
        textarea.setEditable(false);
        final JButton printbtn = new JButton(PRINT);
        final JButton historybtn = new JButton(SHOW_HISTORY);

        printbtn.addActionListener((e) -> {
            controller.setNextString(textfield.getText());
            controller.printCurrentString();
        });
        historybtn.addActionListener((e) -> {
            controller.getHistory().forEach((s) -> {
                textarea.append(s + "\n");
            });
        });

        final JPanel twobuttons = new JPanel();
        twobuttons.setLayout(new BoxLayout(twobuttons, BoxLayout.LINE_AXIS));

        //GUI assemble
        frame.add(canvas);
        canvas.add(textfield, BorderLayout.NORTH);
        canvas.add(textarea, BorderLayout.CENTER);
        canvas.add(twobuttons, BorderLayout.SOUTH);
        twobuttons.add(printbtn);
        twobuttons.add(historybtn);

        //frame settings
        final Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();
        final int sw = (int) screen.getWidth();
        final int sh = (int) screen.getHeight();
        frame.setSize(sw / 2, sh / 2);
        frame.setLocationByPlatform(true);

    }
    private void display(){
        frame.setVisible(true);
    }
    public static void main(){
        final SimpleGUI sg = new SimpleGUI(new SimpleController());
        sg.display();
    }
}
