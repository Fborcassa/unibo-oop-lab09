package it.unibo.mvc;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * A simple implementation of the {@link Controller} interface.
 */
public final class SimpleController implements Controller {

    private String cString;
    private List<String> history = new ArrayList<>();

    @Override
    public void setNextString(String s) {
        Objects.requireNonNull(s);
        this.cString = s;
    }

    @Override
    public void printSetString() {
        IO.println(this.cString);
        history.add(this.cString);
    }

    @Override
    public List<String> getHistory() {
        return new ArrayList<String>(this.history);
    }

    @Override
    public void printCurrentString() {
        if(cString == null) {
            throw new IllegalStateException("no string was previously set");
        }
        IO.println(this.cString);
    }

}
