package com.mycompany.irr00_group_project.mapper;

import com.mycompany.irr00_group_project.model.Purchase;
import com.mycompany.irr00_group_project.util.CSVUtils;

import java.time.LocalDate;
import java.util.*;

/**
 * {@code PurchaseMapper} handles the mapping between {@link Purchase}
 * objects and their CSV representation. It reads and writes purchase
 * data from/to a file, providing basic CRUD operations and filtering by tenant.
 *<p>
 * CSV Format:
 * Header: ["tenantId", "value", "description", "paid", "purchaseDate"]
 * Each row: [String, float, String, boolean, LocalDate]
 */
public class PurchaseMapper extends AbstractMapper<Purchase> {
    private static final String FILE_PATH = "Database/purchases.csv";

    /**
     * Returns the file path used to store purchase data.
     * @return the CSV file path
     */
    @Override
    protected String getFilePath() {
        return FILE_PATH;
    }

    /**
     * Builds a {@link Purchase} object from a row of CSV values.
     * Sets the tenant ID, value, description, paid status, and purchase date.
     * @param row a list of string values from one CSV line
     * @return a {@code Purchase} instance
     */
    @Override
    protected Purchase buildFromRow(List<String> row) {
        List<String> ids = Arrays.asList(row.get(4).split(" "));

        Purchase purchase = new Purchase(
                row.get(0),
                Float.parseFloat(row.get(1)),           // value
                row.get(2),                             // description
                LocalDate.parse(row.get(4)),            // purchaseDate
                ids
        );
        purchase.setPaidStatus(Boolean.parseBoolean(row.get(3)));

        return purchase;
    }

    /**
     * Converts a {@link Purchase} object to a row suitable for writing to CSV.
     * @param purchase the {@code Purchase} to convert
     * @return a list of string values representing the CSV row
     */
    @Override
    protected List<String> toRow(Purchase purchase) {
        String ids = String.join(" ", purchase.getBeneficiaries());


        return List.of(
                purchase.getTenantId(),
                String.valueOf(purchase.getValue()),
                purchase.getDescription(),
                String.valueOf(purchase.isPaid()),
                purchase.getPurchaseDate().toString(),
                ids
        );
    }

    /**
     * Extracts the unique identifier from a row, used to check or remove duplicates.
     * In this context, the primary key is the tenant ID (first column).
     * @param row the row from the CSV file
     * @return the tenant ID
     */
    @Override
    protected String getIdFromRow(List<String> row) {
        return row.getFirst(); // tenantId used for deletion
    }

    /**
     * Returns the header row used in the CSV file for purchases.
     * @return the list of column names
     */
    @Override
    protected List<String> getHeader() {
        return List.of("tenantId", "value", "description", "paid", "purchaseDate", "beneficiaries");
    }

    /**
     * Finds all purchases associated with a specific tenant.
     * @param tenantId the ID of the tenant
     * @return a list of purchases made by the tenant
     */
    public List<Purchase> findByTenantId(String tenantId) {
        return findAll().stream().filter(p -> p.getTenantId().equals(tenantId)).toList();
    }

    /**
     * Deletes all purchase records associated with a specific tenant ID.
     * @param tenantId the tenant whose purchases are to be deleted
     */
    public void deleteByTenantId(String tenantId) {
        List<List<String>> rows = CSVUtils.readCSV(getFilePath());
        List<List<String>> filtered = new ArrayList<>();
        for (List<String> row : rows) {
            if (!row.getFirst().equals(tenantId)) {
                filtered.add(row);
            }
        }
        CSVUtils.writeCSV(getFilePath(), filtered, getHeader());
    }
}