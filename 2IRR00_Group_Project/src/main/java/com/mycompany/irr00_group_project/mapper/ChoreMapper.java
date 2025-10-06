package com.mycompany.irr00_group_project.mapper;

import com.mycompany.irr00_group_project.model.Chore;
import com.mycompany.irr00_group_project.model.Account;
import com.mycompany.irr00_group_project.util.CSVUtils;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * ChoreMapper is responsible for reading from and writing to a CSV file that stores
 * {@link Chore} objects.
 * <p>
 * Each Chore is associated with a {@link Account} and an apartment (by ID). This mapper uses
 * {@link TenantMapper} to resolve assigned tenants when loading data.
 * CSV Format:
 * Header: ["apartmentId", "name", "difficulty", "description",
 * "assignedTenant", "daysToReset", "deadline", "recurrent", "finished"]
 * Each row: [String, String, int, String, String, int, LocalDate, boolean, boolean]
 */
public class ChoreMapper extends AbstractMapper<Chore> {
    private static final String FILE_PATH = "Database/chores.csv";
    private final TenantMapper tenantMapper = new TenantMapper();

    /**
     * Returns the specific file path of the Mapper.
     * @return The file path to the CSV file for chores.
     */
    @Override
    protected String getFilePath() {
        return FILE_PATH;
    }

    /**
     * Builds a {@link Chore} object from a row of CSV values.
     * It retrieves the assigned {@link Account} using the tenant ID and apartment ID.
     * @param row The row read from the CSV file.
     * @return A fully populated {@link Chore} object.
     */
    @Override
    protected Chore buildFromRow(List<String> row) {
        Account assignedTenant = tenantMapper.getAssignedTenantById(row.get(4), row.get(0));
        return new Chore(
                row.get(0), row.get(1), Integer.parseInt(row.get(2)), row.get(3),
                assignedTenant, Integer.parseInt(row.get(5)), LocalDate.parse(row.get(6)),
                Boolean.parseBoolean(row.get(7))
        );
    }

    /**
     * Converts a {@link Chore} object into a CSV row.
     * The tenant ID is stored instead of the full tenant object.
     * @param chore The chore to convert.
     * @return A list of strings representing one row in the CSV.
     */
    @Override
    protected List<String> toRow(Chore chore) {
        return List.of(
                chore.getApartmentId(),
                chore.getName(),
                String.valueOf(chore.getDifficulty()),
                chore.getDescription(),
                chore.getAssignedTenant().getId(),
                String.valueOf(chore.getDaysToReset()),
                chore.getDeadline().toString(),
                String.valueOf(chore.isRecurrent()),
                String.valueOf(chore.isFinished())
        );
    }

    /**
     * Extracts the unique identifier for a Chore.
     * Here, the unique identifier is assumed to be the name.
     * @param row A row of values from the CSV file.
     * @return The name of the chore.
     */
    @Override
    protected String getIdFromRow(List<String> row) {
        return row.get(1); // Name is unique
    }

    /**
     * Returns the specific header of the file scanned by the mapper.
     * @return The CSV header row used for writing new chore records.
     */
    @Override
    protected List<String> getHeader() {
        return List.of(
                "apartmentId", "name", "difficulty", "description",
                "assignedTenant", "daysToReset", "deadline", "recurrent", "finished");
    }

    /**
     *Removes a specific chore using its ID.
     * @param name The ID of the chore
     * @param apartmentId The ID of the apartment
     */
    public void deleteById(String name, String apartmentId) {
        List<List<String>> filtered = new ArrayList<>();
        for (List<String> row : CSVUtils.readCSV(getFilePath())) {
            if (!(getIdFromRow(row).equals(name) && row.getFirst().equals(apartmentId))) {
                filtered.add(row);
            }
        }
        CSVUtils.writeCSV(getFilePath(), filtered, getHeader());
    }

    /**
     *Method looks up in the data structure and retrieves the chore.
     * @param name ID of the chore
     * @param apartmentId The ID of the apartment
     * @return The chore
     */
    public Chore getChoreByID(String name, String apartmentId) {
        for (List<String> row : CSVUtils.readCSV(getFilePath())) {
            if (row.getFirst().equals(apartmentId) && getIdFromRow(row).equals(name)) {
                return buildFromRow(row);
            }
        }
        return null;
    }
}

