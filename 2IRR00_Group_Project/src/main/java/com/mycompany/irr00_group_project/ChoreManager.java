package com.mycompany.irr00_group_project;

import com.mycompany.irr00_group_project.mapper.ChoreMapper;
import com.mycompany.irr00_group_project.model.Chore;
import com.mycompany.irr00_group_project.model.Account;
import java.time.LocalDate;
import java.util.LinkedList;
import java.util.List;

/**
 * Manages creation, modification, and deletion of Chore objects within a tenant apartment context.
 * This class serves as a wrapper around a mutable list of chores. It provides functionality to:
 * - Delete chores from both the UI and the mock database
 * - Validate and create new chores while ensuring uniqueness within an apartment
 * The ChoreManager also handles input validation and delegates data persistence to the ChoreMapper.
 * Note: The list of chores is stored as a mutable LinkedList, even though the class is a record,
 * to allow modification of its contents after instantiation.
 *
 * @param choreList the list of chores managed by this class
 */
public record ChoreManager(List<Chore> choreList) {

    private final static ChoreMapper CHORE_MAPPER = new ChoreMapper();

    /**
     * Custom constructor to ensure the choreList is mutable.
     * @param choreList the list of chores
     */
    public ChoreManager(List<Chore> choreList) {
        this.choreList = new LinkedList<>(choreList);
    }

    /**
     * Method deletes the chore identified
     * by the name and apartmentID parameters from the mock database and choreList.
     * @param chore chore to be deleted
     */
    public void deleteChore(Chore chore) {
        choreList.remove(chore);
        CHORE_MAPPER.deleteById(chore.getName(), chore.getApartmentId());
    }

    /**
     * This method creates a chore and adds it to the chore list in the following way.
     * 1) It gets it parameters from the pop-up in which the user introduces all the chore's details
     * 2) Checks if the parameters are respecting the input rules,
     * and it throws an exception otherwise
     * 3) Creates a chore with the parameters given and adds it to the choreList
     * @param apartmentId    for apartment id of the user
     * @param name           for the name of the chore
     * @param difficulty     for the difficulty of the chore
     * @param description    for the description of the chore
     * @param assignedTenant indicates the assigned tenant of the respective chore
     * @param daysToReset    indicates when a recurrent chore should be reset
     * @param deadline       for chore completion deadline
     * @param recurrent      indicates whether the respective chore is recurrent or not
     */
    public void createAndAddChore(
            String apartmentId, String name, int difficulty, String description,
            Account assignedTenant, int daysToReset, LocalDate deadline, boolean recurrent) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Chore name cannot be empty");
        }
        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("Chore description cannot be empty");
        } else if (description.length() > 255) {
            throw new IllegalArgumentException("Chore description is too long");
        }
        if (assignedTenant == null) {
            throw new IllegalArgumentException("Tenant not assigned");
        }
        if (daysToReset < 0) {
            throw new IllegalArgumentException("Days to reset must be greater or equal than 0");
        }
        if (deadline == null) {
            throw new IllegalArgumentException("Deadline not set");
        } else if (deadline.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("Deadline is before current date");
        }
        if (recurrent && daysToReset == 0) {
            throw new IllegalArgumentException("Days to reset must be greater or equal than 0");
        }

        // checking if the chore already exists in the apartment
        List<Chore> listOfChores = CHORE_MAPPER.findAll();
        for (Chore chore : listOfChores) {
            if (chore.getApartmentId().equals(apartmentId) && chore.getName().equals(name)) {
                throw new IllegalArgumentException("Chore already exists");
            }
        }

        Chore chore = new Chore(
                apartmentId, name, difficulty, description,
                assignedTenant, daysToReset, deadline, recurrent);
        choreList.add(chore);

        // saving the just created chore into the mock database
        CHORE_MAPPER.save(chore);
    }
}
