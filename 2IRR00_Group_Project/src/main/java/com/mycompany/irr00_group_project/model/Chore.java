package com.mycompany.irr00_group_project.model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/**
 * {@code Chore} is the class modelling a chore in one apartment group. It
 * has data about recurrent period, possession of chore and completion. It is
 * mapped from the database by the {@link com.mycompany.irr00_group_project.mapper.ChoreMapper}
 * class and managed by the {@link com.mycompany.irr00_group_project.ChoreManager} class.
 */
public class Chore {

    private final String apartmentId;
    private final String name;
    private int difficulty;
    private String description;
    private Account assignedTenant;
    private int daysToReset;
    private LocalDate deadline;
    private boolean recurrent;
    private boolean finished;

    /**
     * The constructor of the {@code Chore} class.
     * @param apartmentId       is the unique identifier of the {@link Apartment} it is from
     * @param name              is the name of the chore
     * @param difficulty        is the difficulty of the chore (1-5) {@link Integer}
     * @param description       is the description of the chore
     * @param assignedTenant    is the assigned {@link Account} for this task, it marks
     *                       which tenant should do it.
     * @param daysToReset       is the amount of days until the chore recurs
     * @param deadline          is the deadline of the chore, after which the chore either
     *                 disappears or resets, {@link LocalDate}
     * @param recurrent         is true weather this chore should recur or delete itself after
     *                  deadline or completion.
     */
    public Chore(String apartmentId, String name, int difficulty, String description,
                 Account assignedTenant, int daysToReset, LocalDate deadline, boolean recurrent) {
        this.apartmentId = apartmentId;
        this.name = name;
        this.difficulty = difficulty;
        this.description = description;
        this.assignedTenant = assignedTenant;
        this.daysToReset = daysToReset;
        this.deadline = deadline;
        this.recurrent = recurrent;
        finished = false;
    }

    /**
     * Sets the difficulty level of the chore.
     * @param difficulty the difficulty level to set
     */
    public void setDifficulty(int difficulty) {
        this.difficulty = difficulty;
    }

    /**
     * Sets the description of the chore.
     * @param description the description to set
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Sets whether the chore is recurrent.
     * @param recurrent true if recurrent, false otherwise
     */
    public void setRecurrent(boolean recurrent) {
        this.recurrent = recurrent;
    }

    /**
     * Sets whether the chore has been finished.
     * @param finished true if finished, false otherwise
     */
    public void setFinished(boolean finished) {
        this.finished = finished;
    }

    /**
     * Sets the tenant assigned to the chore.
     * @param assignedUser the tenant to assign
     */
    public void setAssignedTenant(Account assignedUser) {
        this.assignedTenant = assignedUser;
    }

    /**
     * Sets the deadline for the chore.
     * @param deadline the deadline date
     */
    public void setDeadline(LocalDate deadline) {
        this.deadline = deadline;
    }

    /**
     * Sets the number of days after which the chore should reset.
     * @param daysToReset number of days to reset
     */
    public void setDaysToReset(int daysToReset) {
        this.daysToReset = daysToReset;
    }

    /**
     * Gets the name of the chore.
     * @return the name of the chore
     */
    public String getName() {
        return name;
    }

    /**
     * Gets the difficulty of the chore.
     * @return the difficulty value
     */
    public int getDifficulty() {
        return difficulty;
    }

    /**
     * Gets the description of the chore.
     * @return the chore description
     */
    public String getDescription() {
        return description;
    }

    /**
     * Gets the tenant assigned to the chore.
     * @return the assigned tenant
     */
    public Account getAssignedTenant() {
        return assignedTenant;
    }

    /**
     * Gets the deadline of the chore.
     * @return the deadline date
     */
    public LocalDate getDeadline() {
        return deadline;
    }

    /**
     * Gets the ID of the apartment associated with the chore.
     * @return the apartment ID
     */
    public String getApartmentId() {
        return apartmentId;
    }

    /**
     * Checks if the chore is recurrent.
     * @return true if recurrent, false otherwise
     */
    public boolean isRecurrent() {
        return recurrent;
    }

    /**
     * Checks if the chore is finished.
     * @return true if finished, false otherwise
     */
    public boolean isFinished() {
        return finished;
    }

    public int getDaysToReset() {
        return daysToReset;
    }

    /**
     * Returns a string representation of the chore object.
     * @return a string containing the chore's deadline, recurrence status,
     * finished status, days to reset, description, difficulty, name, and apartment ID
     */
    @Override
    public String toString() {
        return "Chore{"
                + "deadline=" + deadline
                + ", recurrent=" + recurrent
                + ", finished=" + finished
                + ", daysToReset=" + daysToReset
                + ", description='" + description + '\''
                + ", difficulty=" + difficulty
                + ", name='" + name + '\''
                + ", apartmentId='" + apartmentId + '\''
                + '}';
    }

    /**
     * Calculates the number of days remaining until the deadline.
     * @return the number of days between the current date and the deadline
     */
    public long getRemainingDaysToReset() {
        return ChronoUnit.DAYS.between(LocalDate.now(), deadline);
    }
}

/*
chore_listXXXXXX.csv :
 studentID, name, difficulty, description, lastReset, resetTime(days), recurrent?, completed?,
 groceries_list.csv
 */
