package it.unibo.mvc;

import java.util.List;

/**
 * This interface represents a controller in the MVC pattern,
 * responsible for managing the flow of data between the model and the view.
 */
public interface Controller {

    /**
     * sets the next string to print on stdout.
     * @param s the string to set.
     * 
     * @throws NullPointerException if a null value is given.
     */
    void setNextString(String s);

    /**
     * returns the previously set string.
     * @return the string set previously.
     */
    String getSetString();

    /**
     * returns a list of all previously printed strings.
     * @return the list of strings.
     */
    List<String> getHistory();

    /**
     * prints the currently set string.
     * @throws IllegalStateException if the current string is unset.
     */
    void printCurrentString();
}
