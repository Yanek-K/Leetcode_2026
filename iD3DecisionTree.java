/*
 *
 * iD3DecisionTree.java
 * 
 * Assignment 5
 * Comp 3711 - Applied Artificial Intelligence.
 *
 * Student Name: Yanek Keshavjee
 * Student Number: T00678947
 *
 * A Decision Tree using ID3 Algorithm
 * Use entropy and gain calculation to create subtrees
 * Use the included dataset to test (Dataset is used
 * to predict a student's grade in first year computer science
 * based on math, stats, science and English in high school)
 *
 * csv code comes from here: https://dev.to/sadiul_hakim/comprehensive-csv-file-handling-in-java-tutorial-58fn
 */

import java.util.ArrayList;
import java.util.List;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class iD3DecisionTree {
    public static void main(String[] args) {
        String file = "data.csv";
        String line = "";
        String delimiter = ",";

        List<String[]> data = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {

            // Read the header line
            String headerLine = br.readLine();
            if (headerLine != null) {
                String[] headers = headerLine.split(delimiter);
                System.out.println("Headers: " + String.join(", ", headers));
            }

            // Read data lines
        } catch (IOException e) {
            e.printStackTrace();
        }

        System.out.println("Total rows read: " + data.size());
    }
}