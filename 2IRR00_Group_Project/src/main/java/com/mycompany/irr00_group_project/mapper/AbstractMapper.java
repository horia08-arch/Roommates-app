package com.mycompany.irr00_group_project.mapper;

import com.mycompany.irr00_group_project.util.CSVUtils;

import java.util.ArrayList;
import java.util.List;

/**
 * AbstractMapper is a generic abstract class that defines a CSV-backed repository
 * for mapping Java objects to and from .csv files. It serves as the base for
 * all specific entity mappers (e.g., ApartmentMapper, TenantMapper, etc.).
 *
 * @param <T> The type of object this mapper handles.
 */
public abstract class AbstractMapper<T> {
    /**
     * Returns the specific file path of the Mapper.
     * @return The relative or absolute file path to the CSV file this mapper uses.
     */
    protected abstract String getFilePath();

    /**
     * Converts a row of CSV values into an object of type T.
     *
     * @param row A list of strings representing a row from the CSV file.
     * @return A populated object of type T.
     */
    protected abstract T buildFromRow(List<String> row);

    /**
     * Converts an object of type T into a row suitable for writing to CSV.
     *
     * @param entity The object to convert.
     * @return A list of strings representing a CSV row.
     */
    protected abstract List<String> toRow(T entity);

    /**
     * Extracts the unique ID from a CSV row.
     * This ID is used for lookup and deletion operations.
     *
     * @param row A list of strings representing a CSV row.
     * @return The ID string extracted from the row.
     */
    protected abstract String getIdFromRow(List<String> row);

    /**
     * Returns the specific header of the file scanned by the mapper.
     * @return The list of CSV column headers for the file. Used in write operations.
     */
    protected abstract List<String> getHeader();

    /**
     * Reads all rows from the CSV file and converts them into a list of objects of type T.
     * Skips the header row automatically.
     *
     * @return A list of T objects parsed from the CSV file.
     */
    public List<T> findAll() {
        List<List<String>> rows = CSVUtils.readCSV(getFilePath());
        List<T> entities = new ArrayList<>();
        for (List<String> row : rows) {
            entities.add(buildFromRow(row));
        }
        return entities;
    }

    /**
     * Searches for an object in the CSV by its unique ID.
     *
     * @param id The unique identifier to search for.
     * @return The object of type T if found, or null if not found.
     */
    public T findById(String id) {
        for (List<String> row : CSVUtils.readCSV(getFilePath())) {
            if (getIdFromRow(row).equals(id)) {
                return buildFromRow(row);
            }
        }
        return null;
    }

    /**
     * Appends an object of type T to the CSV file.
     * Adds the header if the file is new or empty.
     *
     * @param entity The object to save.
     */
    public void save(T entity) {
        CSVUtils.appendCSV(getFilePath(), toRow(entity), getHeader());
    }

    /**
     * Deletes the row corresponding to the given ID from the CSV file.
     * Writes back all other rows, preserving the header.
     *
     * @param id The ID of the object to delete.
     */
    public void deleteById(String id) {
        List<List<String>> filtered = new ArrayList<>();
        for (List<String> row : CSVUtils.readCSV(getFilePath())) {
            if (!getIdFromRow(row).equals(id)) {
                filtered.add(row);
            }
        }
        CSVUtils.writeCSV(getFilePath(), filtered, getHeader());
    }
}