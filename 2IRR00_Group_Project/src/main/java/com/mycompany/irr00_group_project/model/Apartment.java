package com.mycompany.irr00_group_project.model;

import com.mycompany.irr00_group_project.CashCalculator;
import com.mycompany.irr00_group_project.ChoreManager;

import java.util.LinkedList;
import java.util.List;

/**
 * {@code Apartment} is the class that models an apartment group. It stores
 * a list of tenants that are part of the group, the chores that those tenants
 * complete on a recurrent basis and the purchases that those tenants make. It
 * is retrieved using the {@link com.mycompany.irr00_group_project.mapper.ApartmentMapper}
 * class from the written database.
 */
public class Apartment {

    private final String apartmentID;
    private final List<Account> tenants;
    private final CashCalculator cashCalculator;
    private final ChoreManager choreManager;

    /**
     * The constructor of the Apartment class.
     * @param apartmentID       is the unique identifier of the {@link Apartment}
     * @param tenants           tenants of the apartment, {@link LinkedList} of type {@link Account}
     * @param chores are chores stored for that apartment, {@link LinkedList} of type {@link Chore}
     * @param cashCalculator    is the {@link Purchase} manager of the apartment group
     */
    public Apartment(String apartmentID, List<Account> tenants,
                     List<Chore> chores, CashCalculator cashCalculator) {
        this.apartmentID = apartmentID;
        this.choreManager = new ChoreManager(chores);
        this.tenants = tenants;
        this.cashCalculator = cashCalculator;
    }

    /**
     * Gets the ID of the apartment.
     * @return the apartment ID
     */
    public String getApartmentID() {
        return apartmentID;
    }

    /**
     * Gets the chore manager responsible for managing chores.
     * @return the ChoreManager instance
     */
    public ChoreManager getChoreManager() {
        return choreManager;
    }

    /**
     * Gets the list of tenants living in the apartment.
     * @return a list of Account objects representing tenants
     */
    public List<Account> getTenants() {
        return tenants;
    }

    /**
     * Counts the number of tenants currently in the apartment.
     * @return the number of tenants
     */
    public int countNumberOfTenants() {
        return tenants.size();
    }

    /**
     * Gets the cash calculator for managing financial tasks.
     * @return the CashCalculator instance
     */
    public CashCalculator getCashCalculator() {
        return cashCalculator;
    }

    /**
     * Gets the list of chores associated with the apartment.
     * @return a list of Chore objects
     */
    public List<Chore> getChores() {
        return choreManager.choreList();
    }

    /**
     * Returns a string representation of the apartment object.
     * @return a string containing the apartment ID, list of tenants,
     *         chores, cash calculator, and chore manager
     */
    @Override
    public String toString() {
        return "Apartment{"
                + "apartmentID='" + apartmentID + '\''
                + ", tenants=" + tenants
                + ", chores=" + choreManager.choreList()
                + ", cashCalculator=" + cashCalculator
                + ", choreManager=" + choreManager
                + '}';
    }
}

/*
apartment_list.csv
apartment_id, chore_list.csv, grocery_list.csv,
 */
