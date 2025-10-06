package com.mycompany.irr00_group_project.model;

import java.time.LocalDate;
import java.util.LinkedList;

/**
 * {@code Tenant} is the class that models one tenant of an apartment group.
 * It remembers data about the specified tenant and their {@link Purchase}
 * history. It is mapped from the database by the
 * {@link com.mycompany.irr00_group_project.mapper.TenantMapper} class and the
 * {@link com.mycompany.irr00_group_project.mapper.AccountMapper} class.
 */
public class Account {

    private String apartmentId;
    private String id;
    private LocalDate joinDate;
    private String firstName;
    private String lastName;
    private LinkedList<Purchase> purchaseHistory;
    private String email;
    private String passwordHash;
    // it remains to add profilePicture

    /**
     * Constructor of the tenant class.
     * @param apartmentId   is the unique identifier of any {@link Apartment}
     * @param id            is the id of the tenant, {@link String}
     * @param date          is the join date of the Tenant {@link LocalDate}
     * @param firstName     is the first name of the user
     * @param lastName      is the last name of the user
     * @param email         is the email of the user
     * @param passwordHash  is the hashed password of the account
     */
    public Account(String apartmentId, String id, LocalDate date,
                   String firstName, String lastName, String email, String passwordHash) {
        this.apartmentId = apartmentId;
        this.id = id;
        this.joinDate = date;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.passwordHash = passwordHash;
        this.purchaseHistory = new LinkedList<>();
    }

    /**
     * Constructor of the tenant class. Used when {@link Account} is used as a record and
     * not as a user reference (app state).
     * @param apartmentId   is the unique identifier of any {@link Apartment}
     * @param id            is the id of the tenant, {@link String}
     * @param date          is the join date of the Tenant {@link LocalDate}
     * @param firstName     is the first name of the user
     * @param lastName      is the last name of the user
     * @param email         is the email of the user
     */
    public Account(String apartmentId, String id,
                   LocalDate date, String firstName, String lastName, String email) {
        this.apartmentId = apartmentId;
        this.id = id;
        this.joinDate = date;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.passwordHash = null;
        this.purchaseHistory = new LinkedList<>();
    }

    /**
     * Constructor of the tenant class. Used when {@link Account} is used as a record and
     * not as a user reference (app state).
     * @param id            is the id of the tenant, {@link String}
     * @param email         is the email of the user
     * @param passwordHash  is the hashed password of the account
     */
    public Account(String email, String id, String passwordHash) {
        this.email = email;
        this.id = id;
        this.passwordHash = passwordHash;
        this.purchaseHistory = new LinkedList<>();
        this.joinDate = LocalDate.now();
        this.firstName = null;
        this.lastName = null;
        this.apartmentId = null;
    }

    /**
     * Default constructor for the Account class.
     * Initializes the account with default or null values. Mainly used
     * when creating placeholder or empty account instances
     */
    public Account() {
        this.apartmentId = null;
        this.id = "0";
        this.joinDate = LocalDate.now();
        this.firstName = null;
        this.lastName = null;
        this.purchaseHistory = new LinkedList<>();
        this.email = null;
        this.passwordHash = null;
    }

    /**
     * Getter for firstName.
     * @return firstName
     */
    public String getFirstName() {
        return firstName;
    }

    /**
     * Getter for id.
     * @return id
     */
    public String getId() {
        return id;
    }

    /**
     * Getter for apartmentId.
     * @return apartmentId
     */
    public String getApartmentId() {
        return apartmentId;
    }

    /**
     * Getter for lastName.
     * @return lastName
     */
    public String getLastName() {
        return lastName;
    }

    /**
     * Getter for email.
     * @return email
     */
    public String getEmail() {
        return email;
    }

    /**
     * Getter for purchaseHistory.
     * @return purchaseHistory
     */
    public LinkedList<Purchase> getPurchaseHistory() {
        return purchaseHistory;
    }

    /**
     * Getter for joinDate.
     * @return joinDate
     */
    public Object getJoinDate() {
        return joinDate;
    }

    /**
     * This method adds a purchase to the purchaseHistory LinkedList.
     * @param purchase represents the purchase to be added to the linked list
     */
    public void addPurchase(Purchase purchase) {
        purchaseHistory.add(purchase);
    }

    /**
     * Getter for passwordHash.
     * @return passwordHash
     */
    public String getPasswordHash() {
        return passwordHash;
    }

    /**
     * Setter for firstName.
     * @param text represents the firstname to be set
     */
    public void setFirstName(String text) {
        this.firstName = text;
    }

    /**
     * Setter for email.
     * @param username represents the email to be set
     */
    public void setEmail(String username) {
        this.email = username;
    }

    /**
     * Setter for passwordHash.
     * @param passwordHash represents the passwordHash to be set
     */
    public void setPassword(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    /**
     * Setter for lastName.
     * @param text represents the lastName to be set
     */
    public void setLastName(String text) {
        this.lastName = text;
    }

    /**
     * Setter for apartmentId.
     * @param selectedItem represents the apartmentId to be set
     */
    public void setApartmentId(String selectedItem) {
        apartmentId = selectedItem;
    }

    /**
     * Setter for joinDate.
     * @param joinDate represents the joinDate to be set
     */
    public void setJoinDate(LocalDate joinDate) {
        this.joinDate = joinDate;
    }

    /**
     * Setter for id.
     * @param id represents the id to be set
     */
    public void setID(String id) {
        this.id = id;
    }

    /**
     * Returns a string representation of the tenant object.
     * @return a formatted string containing the tenant's apartment ID, ID,
     *         join date, first name, last name, and email
     */
    @Override
    public String toString() {
        return "Tenant{"
               +  "apartmentId='" + apartmentId + '\''
               +  ", id='" + id + '\''
               +  ", joinDate=" + joinDate
               +  ", firstName='" + firstName + '\''
               +  ", lastName='" + lastName + '\''
               +  ", email='" + email + '\''
               +  '}';
    }

    /**
     * Computes the hash code for this tenant based on its ID.
     * @return the hash code of the ID field if not null, or 0 otherwise
     */
    @Override
    public int hashCode() {
        return id != null ? id.hashCode() : 0;
    }

    /**
     * Compares this Account object to another for equality.
     * @param obj the object to compare with
     * @return true if the other object is an Account and has the same id, false otherwise
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Account other = (Account) obj;
        return id != null && id.equals(other.id);
    }
}

/*
tenant_listXXXXX.csv :
apartmentId, tenantId, join_date, first_name, last_name, email, purchaseHistory,
 */
