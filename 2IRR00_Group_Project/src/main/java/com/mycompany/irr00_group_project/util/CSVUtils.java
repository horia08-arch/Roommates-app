package com.mycompany.irr00_group_project.util;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.*;
import java.util.function.Function;

/**
 * {@code CSVUtils} provides utility methods for reading from, writing to, and appending
 * CSV files in a structured manner. Each method operates on files using standard Java I/O.
 * <p>
 * All rows are assumed to be comma-separated. The first line is treated as a header and is
 * optionally skipped or written depending on the method used.
 */
public class CSVUtils {

    /**
     * Reads a CSV file and returns all rows as a list of lists of strings.
     * The first line (assumed to be the header) is skipped automatically.
     * @param filePath the path to the CSV file
     * @return a list of rows, where each row is a list of string values
     */
    public static List<List<String>> readCSV(String filePath) {
        List<List<String>> rows = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            boolean firstLine = true;

            while ((line = reader.readLine()) != null) {
                if (firstLine) {
                    firstLine = false;
                    continue;
                }
                rows.add(Arrays.asList(line.split(",")));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return rows;
    }

    /**
     * Overwrites the contents of a CSV file with the provided rows and header.
     * The header is written as the first line, followed by all data rows.
     * @param filePath the path to the CSV file
     * @param rows     a list of rows to write
     * @param header   the CSV column headers
     */
    public static void writeCSV(String filePath, List<List<String>> rows, List<String> header) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            writer.write(String.join(",", header));
            writer.newLine();

            for (List<String> row : rows) {
                writer.write(String.join(",", row));
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Appends a new row to the end of a CSV file. If the file does not exist or is empty,
     * the header is written first.
     * @param filePath the path to the CSV file
     * @param row      the data row to append
     * @param header   the header to write if the file is new or empty
     */
    public static void appendCSV(String filePath, List<String> row, List<String> header) {
        boolean writeHeader = !(new File(filePath).exists()) || new File(filePath).length() == 0;

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath, true))) {
            if (writeHeader) {
                writer.write(String.join(",", header));
                writer.newLine();
            }

            writer.write(String.join(",", row));
            writer.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Same as appendCSV, but instead of mindlessly appending any entry, it checks
     * weather the entry already exists and updates it.
     * @param filePath      is the path of the .csv to be accessed
     * @param newRow        is the row to append
     * @param header        is the header of the specified .csv file
     * @param getIdFromRow  is the specific function for the object where the id is located
     */
    public static void upsertCSV(
            String filePath,
            List<String> newRow,
            List<String> header,
            Function<List<String>,
            String> getIdFromRow
    ) {
        List<List<String>> rows = readCSV(filePath);
        String newId = getIdFromRow.apply(newRow);
        boolean replaced = false;

        for (int i = 0; i < rows.size(); i++) {
            if (getIdFromRow.apply(rows.get(i)).equals(newId)) {
                rows.set(i, newRow);
                replaced = true;
                break;
            }
        }

        if (!replaced) {
            rows.add(newRow);
        }

        writeCSV(filePath, rows, header);
    }
}
