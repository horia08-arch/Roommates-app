package com.mycompany.irr00_group_project.mapper;

import com.mycompany.irr00_group_project.model.Purchase;
import com.mycompany.irr00_group_project.model.Account;
import com.mycompany.irr00_group_project.util.CSVUtils;

import java.time.LocalDate;
import java.util.LinkedList;
import java.util.List;

/**
 * {@code TenantMapper} provides functionality to read/write {@link Account} objects
 * from/to a CSV file. It extends {@link AbstractMapper} to standardize CSV persistence
 * and supports loading purchase history from {@link PurchaseMapper}.
 * CSV Format:
 * Header: ["apartmentId", "id", "joinDate", "firstName", "lastName", "email"]
 * Each row: [String, String, LocalDate, String, String, String]
 */
public class TenantMapper extends AbstractMapper<Account> {
    private static final String FILE_PATH = "Database/accounts.csv";
    private final PurchaseMapper purchaseMapper = new PurchaseMapper();

    /**
     * Returns the path to the CSV file containing tenant data.
     * @return the tenant CSV file path
     */
    @Override
    protected String getFilePath() {
        return FILE_PATH;
    }

    /**
     * Converts a CSV row into a {@link Account} object. Loads purchases for the tenant.
     * @param row the CSV row as a list of strings
     * @return the constructed {@code Tenant} object
     */
    @Override
    protected Account buildFromRow(List<String> row) {
        Account tenant = new Account(
                row.get(0),
                row.get(1),
                LocalDate.parse(row.get(2)),
                row.get(3),
                row.get(4),
                row.get(5));
        LinkedList<Purchase> purchases =
                new LinkedList<>(purchaseMapper.findByTenantId(row.get(1)));
        purchases.forEach(tenant::addPurchase);
        return tenant;
    }

    /**
     * Converts a {@link Account} object into a CSV row.
     * @param tenant the tenant object
     * @return list of strings representing the tenant as a row
     */
    @Override
    protected List<String> toRow(Account tenant) {
        return List.of(
                tenant.getId(),
                tenant.getJoinDate().toString(),
                tenant.getFirstName(),
                tenant.getLastName(),
                tenant.getEmail()
        );
    }

    /**
     * Extracts the tenant's ID from a CSV row. Used to identify records.
     * @param row the CSV row
     * @return the tenant ID
     */
    @Override
    protected String getIdFromRow(List<String> row) {
        return row.get(1);
    }

    /**
     * Returns the expected CSV header row for tenants.
     * @return list of column headers
     */
    @Override
    protected List<String> getHeader() {
        return List.of(
                "apartmentId", "id", "joinDate",
                "firstName", "lastName", "email", "passwordHash"
        );
    }

    /**
     * Returns a tenant that matches both ID and apartmentId.
     * Used in ChoreMapper to verify assignment validity.
     * @param id the tenant ID
     * @param apartmentId the apartment ID the tenant belongs to
     * @return the matching Account or null if not found
     */
    public Account getAssignedTenantById(String id, String apartmentId) {
        for (List<String> row : CSVUtils.readCSV(getFilePath())) {
            if (row.getFirst().equals(apartmentId) && getIdFromRow(row).equals(id)) {
                return buildFromRow(row);
            }
        }
        return null;
    }

}
