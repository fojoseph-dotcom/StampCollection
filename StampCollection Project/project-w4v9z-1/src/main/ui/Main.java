package ui;

import java.io.FileNotFoundException;

// Credit of code to the JsonSerializationDemo project provided by CPSC 210 UBCV

public class Main {
    public static void main(String[] args) {
        try {
            new LogginStamp();
        } catch (FileNotFoundException e) {
            System.out.println("Unable to run application: file not found");
        }
    }
}
