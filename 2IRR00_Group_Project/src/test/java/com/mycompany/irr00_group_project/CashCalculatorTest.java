package com.mycompany.irr00_group_project;

import com.mycompany.irr00_group_project.model.Account;
import com.mycompany.irr00_group_project.model.Purchase;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Class used for testing the CashCalculator.
 */
public class CashCalculatorTest {

    private Account accountA;
    private Account accountB;
    private Account accountC;
    private LocalDate date;

    /**
     * Creates 3 Accounts used for tests.
     */
    @BeforeEach
    public void setUp() {
        accountA = new Account("apt1", "1", date, "Gigi", "Becali", "becali@gmail.com");
        accountB = new Account("apt1", "2", date, "Simona", "Halep", "halep@gmail.com");
        accountC = new Account("apt1", "3", date, "David", "Popovici", "popovici@gmail.com");
    }

    @Test
    void testCalculateApartmentDebtsSingleBeneficiary() {
        Purchase purchase = new Purchase("1", 10f, "Dinner", date, List.of("2"));
        accountA.addPurchase(purchase);
        LinkedList<Account> tenants = new LinkedList<>(List.of(accountA, accountB));
        CashCalculator calculator = new CashCalculator(tenants);
        Map<Account, Float> result = calculator.calculateApartmentDebts(tenants, accountA);

        assertEquals(0f, result.get(accountA), 1e-6f);
        assertEquals(-10f, result.get(accountB), 1e-6f);
    }

    @Test
    void testCalculateApartmentDebtsMultipleBeneficiariesIncludingPayer() {
        Purchase purchase = new Purchase("1", 30f, "Groceries", date, List.of("1", "2", "3"));
        accountA.addPurchase(purchase);

        CashCalculator calculator =
                new CashCalculator(new LinkedList<>(List.of(accountA, accountB, accountC)));
        Map<Account, Float> result = calculator.calculateApartmentDebts(
                new LinkedList<>(List.of(accountA, accountB, accountC)), accountA);

        assertEquals(0f,   result.get(accountA), 1e-6f);
        assertEquals(-10f, result.get(accountB), 1e-6f);
        assertEquals(-10f, result.get(accountC), 1e-6f);
    }

    @Test
    void testCalculateApartmentDebtsIgnoresEmptyBeneficiaries() {
        /// Purchase with no beneficiaries should be skipped
        Purchase purchase = new Purchase("1", 50f, "Invalid", date, List.of());
        accountA.addPurchase(purchase);

        CashCalculator calculator = new CashCalculator(
                new LinkedList<>(List.of(accountA, accountB)));
        Map<Account, Float> result = calculator.calculateApartmentDebts(
                new LinkedList<>(List.of(accountA, accountB)), accountA);

        assertEquals(0f, result.get(accountA), 1e-6f);
        assertEquals(0f, result.get(accountB), 1e-6f);
    }

    @Test
    void testCalculateApartmentDebtsThrowsOnUnknownPayer() {
        /// Payer ID "X" not in tenants
        Purchase purchase = new Purchase("X", 10f, "Error", date, List.of("A"));
        accountB.addPurchase(purchase);

        CashCalculator calculator = new CashCalculator(
            new LinkedList<>(Arrays.asList(accountA, accountB)));
        assertThrows(NullPointerException.class, () -> calculator.calculateApartmentDebts(
                new LinkedList<>(List.of(accountA, accountB)), accountA));
    }

    @Test
    void testCalculateApartmentDebtsThrowsOnUnknownBeneficiary() {
        /// Beneficiary ID "Z" not in tenants
        Purchase purchase = new Purchase("1", 10f, "Error", date, List.of("Z"));
        accountA.addPurchase(purchase);

        CashCalculator calculator = new CashCalculator(
                new LinkedList<>(Arrays.asList(accountA, accountB)));
        assertThrows(NullPointerException.class, () ->
                calculator.calculateApartmentDebts(
                        new LinkedList<>(List.of(accountA, accountB)), accountA));

    }

}
