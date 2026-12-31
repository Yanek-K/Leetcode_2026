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
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class iD3DecisionTree {

    // 0 for Math, 1 for Stat, 2, for Science, 3 for Eng
    private static double gain(List<String[]> data, int attribute) {
        double startingEntropy = getEntropy(data);

        Map<String, List<String[]>> split = splitAttribute(data, attribute);
        double currentEntropy = 0;

        for (List<String[]> group : split.values()) {
            double weight = (double) group.size() / data.size();
            double entropy = getEntropy(group);
            currentEntropy += (weight * entropy);
        }

        return startingEntropy - currentEntropy;
    }

    private static Map<String, List<String[]>> splitAttribute(List<String[]> data, int attribute) {
        Map<String, List<String[]>> result = new HashMap<>();

        for (String[] row : data) {
            String value = row[attribute]; // 0 for Math, 1 for Stat, 2, for Science, 3 for Eng
            result.computeIfAbsent(value, k -> new ArrayList<>()).add(row);
        }

        return result;
    }

    private static double getEntropy(List<String[]> data) {
        Map<String, Integer> counts = countClasses(data);

        int size = data.size();

        double total = 0;

        for (Integer count : counts.values()) {
            double pi = (double) count / size;
            double pilog2pi = (-1) * pi * Math.log(pi) / Math.log(2);

            total += pilog2pi;
        }

        return total;

    }

    private static Map<String, Integer> countClasses(List<String[]> data) {
        Map<String, Integer> counts = new HashMap<>();
        for (String[] row : data) {
            String label = row[row.length - 1]; // the last column of the row
            counts.put(label, counts.getOrDefault(label, 0) + 1); // add 1 to the count
        }
        return counts;
    }

    private static String[] parseCSVLine(String line, String delimiter) {
        List<String> values = new ArrayList<>();
        StringBuilder currentValue = new StringBuilder();

        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);

            if (c == delimiter.charAt(0)) {
                values.add(currentValue.toString());
                currentValue = new StringBuilder();
            } else {
                currentValue.append(c);
            }
        }

        values.add(currentValue.toString());

        return values.toArray(new String[0]);
    }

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
            while ((line = br.readLine()) != null) {
                String[] values = parseCSVLine(line, delimiter);
                data.add(values);

                // System.out.println("Row: " + String.join(" | ", values));

            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        Map<String, Integer> counts = countClasses(data);
        System.out.println(counts);
        System.out.println("Total rows read: " + data.size());
        System.out.println(getEntropy(data));

        // 0 for Math, 1 for Stat, 2, for Science, 3 for Eng
        Map<String, List<String[]>> groups = splitAttribute(data, 1);

        for (Map.Entry<String, List<String[]>> entry : groups.entrySet()) {
            System.out.println(entry.getKey() + ":");
            for (String[] row : entry.getValue()) {
                System.out.println("   " + Arrays.toString(row));
            }
        }

        System.out.println(gain(data, 1));
    }
}