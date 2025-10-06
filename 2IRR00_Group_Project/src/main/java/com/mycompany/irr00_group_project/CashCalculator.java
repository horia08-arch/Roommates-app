package com.mycompany.irr00_group_project;

import com.mycompany.irr00_group_project.model.Purchase;
import com.mycompany.irr00_group_project.model.Account;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/**
 * {@code CashCalculator} handles calculations for a given tenant regarding purchases
 * made by other tenants of the same apartment. It uses {@link Purchase} to read records of
 * purchases.
 * <p>
 * Represents solution for main use case, tracking and paying back debts as well as tracking
 * the tenants of the apartment that owe money to said tenant.
 */
public class CashCalculator {

    private LinkedList<Purchase> history;

    /**
     * Takes in a LinkedList representing the {@link Account} objects coupled to the apartment
     * and compiles their purchase histories so that they can be worked with.
     * @param tenants the apartment's tenants
     */
    public CashCalculator(List<Account> tenants) {
        history = new LinkedList<>();
        for (Account tenant : tenants) {
            history.addAll(tenant.getPurchaseHistory().stream()
                    .filter(t -> !t.isPaid())
                    .toList()
            );
        }
    }

    /**
     * Searches the specified {@link Account} through its unique id.
     * @param tenants   are the list of tenants to search
     * @param id        is the unique identifier that every {@link Account} has
     * @return the Tenant from {@param tenants} with the same {@param id}
     */
    private Account getTenantById(LinkedList<Account> tenants, String id) {
        for (Account tenant : tenants) {
            if (tenant.getId().equals(id)) {
                return tenant;
            }
        }
        return null;
    }

    /**
     * Calculates the debts a creditor has towards the other tenants. It calculates each balance
     * by iterating through the purchase history and splitting each purchase by its beneficiaries.
     * @param tenants               is the list of tenants of the apartment
     * @param creditor              is the {@link Account} that is referenced as debtor
     * @return a {@code Map<Tenant, Float>} that hashes each value owed to or by {@param creditor}
     * to the respective {@link Account}
     * @throws NullPointerException if Purchase id is not found among current tenants, implies
     * that said purchase should have been forgiven before previous apartment switch or
     * creditor / beneficiary no longer exists
     */
    public Map<Account, Float> calculateApartmentDebts(LinkedList<Account> tenants,
                                                       Account creditor)
            throws NullPointerException {
        Map<Account, Float> balanceMap = new HashMap<>();
        tenants.forEach(t -> balanceMap.put(t, 0f));

        for (Purchase purchase : history) {
            Account payer = getTenantById(tenants, purchase.getTenantId());

            //If purchase wrongly formatted, handle exception.
            if (payer == null) {
                throw new NullPointerException(
                        "Tenant not found, purchase payer id: "
                        + purchase.getTenantId()
                                + " not found.\nEither purchase invalid or wrong bring-up."
                );
            }

            LinkedList<Account> beneficiaries = new LinkedList<>();

            //retrieve beneficiaries
            for (String id : purchase.getBeneficiaries()) {
                Account tenant = getTenantById(tenants, id);
                if (tenant == null) {
                    throw new NullPointerException(
                            "Tenant not found, purchase beneficiary id: "
                            + id + " not found.\nEither purchase invalid or wrong bring-up."
                    );
                }
                beneficiaries.add(getTenantById(tenants, id));
            }

            if (!tenants.contains(payer) || beneficiaries.isEmpty()) {
                continue;
            }

            float share = purchase.getValue() / beneficiaries.size();

            for (Account b : beneficiaries) {
                if (!b.equals(payer)) {
                    balanceMap.merge(b, -share, Float::sum);
                }
            }

            // float payerGain = purchase.getValue() - (beneficiaries.contains(payer) ? share : 0f);
            //   balanceMap.merge(payer, payerGain, Float::sum);
        }

        float refBalance = balanceMap.get(creditor);
        balanceMap.replaceAll((t, v) -> v - refBalance);

        return balanceMap;
    }

    //public void forgiveCommonDebt(Map<Tenant, Float> balances) {
    //    float minContribution = balances.values().stream()
    //            .filter(v -> v > 0)
    //            .min(Float::compare)
    //            .orElse(0f);

    //    for (Map.Entry<Tenant, Float> entry : balances.entrySet()) {
    //        float balance = entry.getValue();

    //        if (balance > 0) {
    //            entry.setValue(balance - minContribution);
    //        } else if (balance < 0) {
    //            entry.setValue(Math.min(0, balance + minContribution));
    //        }
    //    }
    //}

}
