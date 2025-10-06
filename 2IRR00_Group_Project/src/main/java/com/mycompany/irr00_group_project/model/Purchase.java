package com.mycompany.irr00_group_project.model;

import java.time.LocalDate;
import java.util.List;

/**
 * {@code Purchase} is the class that models a purchase done by a tenant in the
 * apartment group. It stores data about the payer, the beneficiaries of the
 * payment and about the payment itself. It is mainly used as a record keeper
 * for the {@link com.mycompany.irr00_group_project.CashCalculator} class to
 * calculate the amount of money owed to everyone by each tenant. It is mapped from
 * the database by the class {@link com.mycompany.irr00_group_project.mapper.PurchaseMapper}
 */
public class Purchase {

    private final String tenant;
    private final float value;
    private final String description;
    private boolean paid;
    private final LocalDate purchaseDate;
    private final List<String> beneficiaries;

    /**
     * Constructor of the {@code Purchase} class.
     * @param tenantId      is the id of the payer, {@link String}
     * @param value         is the value of the payment {@link Float}
     * @param description   is the description of what was bought
     * @param purchaseDate  is the date that the purchase was done {@link LocalDate}
     * @param ids           are the ids of the beneficiaries of said payment,
     * {@link List} of {@link String}
     */
    public Purchase(String tenantId, float value, String description,
                    LocalDate purchaseDate, List<String> ids) {
        this.tenant = tenantId;
        this.value = value;
        this.description = description;
        this.paid = false;
        this.purchaseDate = purchaseDate;
        this.beneficiaries = ids;
    }

    /**
     * Gets the value of the purchase.
     * @return the float value
     */
    public float getValue() {
        return value;
    }

    /**
     * Gets the tenant ID associated with the purchase.
     * @return the tenant ID
     */
    public String getTenantId() {
        return tenant;
    }

    /**
     * Gets the description of the purchase.
     * @return the description
     */
    public String getDescription() {
        return description;
    }

    /**
     * Sets the paid status of the purchase.
     * @param paid true if paid, false otherwise
     */
    public void setPaidStatus(boolean paid) {
        this.paid = paid;
    }

    /**
     * Gets the purchase date.
     * @return the purchase date
     */
    public LocalDate getPurchaseDate() {
        return purchaseDate;
    }

    /**
     * Checks if the purchase has been paid.
     * @return true if paid, false otherwise
     */
    public boolean isPaid() {
        return paid;
    }

    /**
     * Gets the list of beneficiaries for the purchase.
     * @return a list of beneficiary names
     */
    public List<String> getBeneficiaries() {
        return beneficiaries;
    }

    /**
     * Returns a string representation of the purchase.
     * @return a string containing the tenant ID, value, description, paid status, and purchase date
     */
    @Override
    public String toString() {
        return "Purchase{"
                + "tenantId='" + getTenantId() + '\''
                + ", value=" + value
                + ", description='" + description + '\''
                + ", paid=" + paid
                + ", purchaseDate=" + purchaseDate
                + '}';
    }
}

/*
purchase_historyXXXXXX.csv :
 value, desc, purchaseDate, paid?.
 */