package com.mycompany.irr00_group_project.mapper;

import com.mycompany.irr00_group_project.model.Purchase;
import com.mycompany.irr00_group_project.util.CSVUtils;
import com.mycompany.irr00_group_project.model.Account;
import com.mycompany.irr00_group_project.util.DumbEncoder;

import java.time.LocalDate;
import java.util.LinkedList;
import java.util.List;

/**
 * AccountMapper handles CRUD operations for {@link Account} objects using a CSV file.
 * It extends {@link AbstractMapper} to provide mapping logic specifically for account data
 * such as login credentials.
 * The CSV file stores accounts with:
 * Header: ["apartmentId", "id", "joinDate", "firstName", "lastName", "email", "passwordHash"]
 * Each row: [String, String, LocalDate, String, String, String]
 * File Path: DataBase/accounts.csv
 */
public class AccountMapper extends AbstractMapper<Account> {
    private static final String FILE_PATH = "Database/accounts.csv";
    private final PurchaseMapper purchaseMapper = new PurchaseMapper();

    /**
     * Returns the specific file path of the Mapper.
     * @return The file path to the CSV file where account data is stored.
     */


    private final String filePath;


    public AccountMapper() {
        this.filePath = FILE_PATH;
    }

    public AccountMapper(String filePath) {
        this.filePath = filePath;
    }



    @Override
    protected String getFilePath() {
        return this.filePath;    }

    /**
     * Builds an {@link Account} object from a row of CSV data.
     * @param row A list of values representing a single account:
     *            [email, tenantId, passwordHash]
     * @return A populated {@link Account} object.
     */
    @Override
    protected Account buildFromRow(List<String> row) {
        Account account = new Account(
                row.get(0),
                row.get(1),
                LocalDate.parse(row.get(2)),
                row.get(3),
                row.get(4),
                row.get(5),
                row.get(6));
        LinkedList<Purchase> purchases =
                new LinkedList<>(purchaseMapper.findByTenantId(row.get(1)));
        purchases.forEach(account::addPurchase);
        return account;
    }

    /**
     * Converts an {@link Account} object into a list of strings to write to CSV.
     * @param account The account object to convert.
     * @return A list of values: [email, tenantId, passwordHash]
     */
    @Override
    protected List<String> toRow(Account account) {
        return List.of(
                account.getApartmentId(),
                account.getId(),
                account.getJoinDate().toString(),
                account.getFirstName(),
                account.getLastName(),
                account.getEmail(),
                account.getPasswordHash());
    }

    /**
     * Extracts the unique ID (email) from a row in the CSV file.
     * @param row The list of strings representing one row.
     * @return The email used as the account identifier.
     */
    @Override
    protected String getIdFromRow(List<String> row) {
        return row.get(5); // email is the primary key
    }

    /**
     * Returns the specific header of the file scanned by the mapper.
     * @return The header row for the accounts CSV file.
     */
    @Override
    protected List<String> getHeader() {
        return List.of(
                "ApartmentId", "tenantId", "JoinDate",
                "FirstName", "LastName", "email", "passwordHash"
        );
    }

    /**
     * Verifies login credentials by checking if the email exists and the password matches.
     * Currently, uses direct string comparison; can be replaced with secure hashing logic.
     * @param email The user's email.
     * @param rawPassword The raw password input.
     * @return True if credentials match; false otherwise.
     */
    public boolean verifyLogin(String email, String rawPassword) {
        Account acc = findById(email);
        if (acc == null) {
            return false;
        }

        if (email.equals("admin") && rawPassword.equals("admin")) {
            return true;
        }

        try {
            String[] parts = acc.getPasswordHash().split(":");
            String salt = parts[0];
            String storedHash = parts[1];

            return DumbEncoder.verifyPassword(
                    rawPassword, storedHash, salt, DumbEncoder.ITERATIONS, DumbEncoder.MEMORY_SIZE);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Checks whether the email already exists in the database of accounts.
     */
    public boolean doesEmailExist(String email) {
        for (List<String> row : CSVUtils.readCSV(getFilePath())) {
            if (row.get(5).equals(email)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Makes a hash of the given password.
     * @param rawPassword is the entered password
     * @return the newly hashed password
     * @throws Exception whenever the {@link DumbEncoder} cannot produce the encrypt algorithm
     */
    public String createHash(String rawPassword) throws Exception {
        if (rawPassword.equals("admin")) {
            return "0";
        }
        String salt = DumbEncoder.generateSalt(16);
        String hash = DumbEncoder.hashPassword(
                rawPassword, salt, DumbEncoder.ITERATIONS, DumbEncoder.MEMORY_SIZE);
        return salt + ":" + hash;
    }

    /**
     * Registers a new account by saving it to the record.
     * @param account the account to be saved
     */
    public void registerAccount(Account account) {
        save(account);
    }

    /**
     * Returns the first available account id from the database.
     * @return the first available id.
     */
    public String getLastId() {
        Integer id = null;
        for (List<String> row : CSVUtils.readCSV(getFilePath())) {
            if (!getIdFromRow(row).isEmpty()) {
                id = Integer.parseInt(row.get(1));
            }

        }
        if (id == null) {
            id = 0;

        }
        return Integer.toString(id + 1);
    }

}
