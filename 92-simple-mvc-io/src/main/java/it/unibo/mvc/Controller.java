package it.unibo.mvc;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintStream;

/**
 * Application controller. Performs the I/O.
 */
public class Controller {

    private File file = new File(System.getProperty("user.home")
        + System.getProperty("file.separator")
        + "output.txt"); //does this count as a magic string?;


    public void setCurrentFile(File file){
        this.file = file;
    }

    public File getCurrentFile(){
        return this.file;
    }

    public String getFilePath(){
        return this.file.getAbsolutePath();
    }

    //a catch would be likely better so i can print an exact message, but it feels bloaty too?
    public void writeOnFile(String whattowrite) throws FileNotFoundException{
        try(PrintStream filestream = new PrintStream(this.file)){
            filestream.print(whattowrite);
        } catch (IOException e) {
            IO.println("IO error !!!!!!!!");
        }
    }




}
