package com.mycompany.irr00_group_project.mapper;

import com.mycompany.irr00_group_project.CashCalculator;
import com.mycompany.irr00_group_project.model.Apartment;
import com.mycompany.irr00_group_project.model.Chore;
import com.mycompany.irr00_group_project.model.Account;
import com.mycompany.irr00_group_project.util.CSVUtils;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/**
 * ApartmentMapper is a CSV-based repository for managing {@link Apartment} objects.
 * It extends {@link AbstractMapper} to provide persistence and retrieval logic using a flat
 * CSV structure.
 * <p>
 * This class also loads related entities, such as {@link Account}s and {@link Chore}s, using
 * their respective mappers and filtering by apartment ID.
 * CSV Format:
 * Header: ["apartmentID"]
 * Each row: [apartmentID]
 */
public class ApartmentMapper extends AbstractMapper<Apartment> {

    private static final String FILE_PATH = "Database/apartments.csv";
    private final TenantMapper tenantMapper = new TenantMapper();
    private final ChoreMapper choreMapper = new ChoreMapper();

    /**
     * Returns the specific file path of the Mapper.
     * @return The file path to the CSV file where apartment data is stored.
     */

    private final String filePath;

    /// production ctor
    public ApartmentMapper() {
        this(FILE_PATH);
    }

    /// test‐only ctor
    public ApartmentMapper(String filePath) {
        this.filePath = filePath;
    }


    @Override
    protected String getFilePath() {
        return FILE_PATH;
    }

    /**
     * Builds an {@link Apartment} object from a CSV row.
     * Also retrieves and injects related {@link Account} and {@link Chore} data that
     * match the apartment's ID.
     * @param row A single-row list containing the apartment ID.
     * @return A fully constructed {@link Apartment} object with tenants and chores loaded.
     */
    @Override
    protected Apartment buildFromRow(List<String> row) {
        String apartmentId = row.getFirst();
        List<Account> tenants = tenantMapper.findAll().stream()
                .filter(t -> t.getApartmentId().equals(row.getFirst()))
                .toList();
        List<Chore> chores = choreMapper.findAll().stream()
                .filter(c -> c.getApartmentId().equals(row.getFirst()))
                .toList();

        return new Apartment(
                apartmentId,
                tenants,
                chores,
                new CashCalculator(tenants));
    }

    /**
     * Converts an {@link Apartment} object into a CSV-compatible row.
     * Only the apartment ID is stored directly; related data is stored in their own CSV files.
     * @param apartment The apartment to convert.
     * @return A list containing just the apartment ID.
     */
    @Override
    protected List<String> toRow(Apartment apartment) {
        return List.of(String.valueOf(apartment.getApartmentID()));
    }

    /**
     * Extracts the apartment ID (as string) from the CSV row.
     * @param row The row from the CSV file.
     * @return The apartment ID as a string.
     */
    @Override
    protected String getIdFromRow(List<String> row) {
        return row.getFirst();
    }

    /**
     * Returns the specific header of the file scanned by the mapper.
     * @return The header row for the apartments CSV file.
     */
    @Override
    protected List<String> getHeader() {
        return List.of("apartmentID");
    }

    /**
     * Extracts all available apartments in the database.
     * @return the Apartment ids of the existing apartments
     */
    public List<String> extractAvailableApartments() {
        List<String> result = new ArrayList<>();
        for (List<String> row : CSVUtils.readCSV(getFilePath())) {
            if (!getIdFromRow(row).isEmpty()) {
                result.add(row.getFirst());
            }
        }
        return result;
    }

    /**
     * Method for adding a new apartment to the database.
     * @param apartment apartment received to add.
     */
    public void addApartment(Apartment apartment) {
        save(apartment);
    }
}
