// Java program to write to file

package com.writing;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

// Main class
public class Main {

    // Main method to run java program
    public static void main(String[] args) throws IOException {

        // Creating scanner object
        FileWriter myWriter = new FileWriter("textFile.txt");
        myWriter.write("Now file is not empty.");
        myWriter.close();
        System.out.println("Successfully wrote to a file.");
    }
}