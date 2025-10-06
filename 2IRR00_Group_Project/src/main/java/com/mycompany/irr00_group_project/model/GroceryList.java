package com.mycompany.irr00_group_project.model;

import com.mycompany.irr00_group_project.observer.Generator;
import com.mycompany.irr00_group_project.observer.GeneratorListener;
import com.mycompany.irr00_group_project.observer.GeneratorObserver;

import java.util.ArrayList;
import java.util.Set;

/**
 * The grocery list contains items that needs to be bought.
 * When an element is inserted in the list, it should be added into
 * the database.
 * When an element is checked off the "to buy" list of the UI,
 * it means that it should be deleted from the database and the sum
 * of money should be added to the CashCalculator.
 */
public class GroceryList implements GeneratorListener {
    public ArrayList<Item> items;

    /**
     * We initialize it as an empty list.
     */
    public GroceryList() {
        this.items = new ArrayList<Item>();
    }

    public GroceryList(ArrayList<Item> items) {
        this.items = items;
    }

    /**
     * When adding an item, we should check whether an item with the
     * exact same name already exists. If so, we throw an exception.
     * Otherwise, we add it.
     */
    public void addItem(Item item) {
        boolean okToAdd = true;

        for (Item i : this.items) {
            if (i.getName().equals(item.getName())) {
                okToAdd = false;
                break;
            }
        }

        if (okToAdd) {
            this.items.add(item);
        } else {
            throw new IllegalArgumentException("Item already exists. "
            + "You can change the description of the already existing one.");
        }
    }

    /**
     * IDK if throwing the exception makes sense here but whatever.
     * Before deleting the item, we send the price of what has just been bought to CashCalculator
     */
    public void removeItem(Item item) {
        if (this.items.contains(item)) {
            this.items.remove(item);
        } else {
            throw new IllegalArgumentException("Item does not exist.");
        }
    }

    @Override
    public void combinationGenerated(Set<String> list) {

    }


    /**
     * Class of elements that are added in the grocery list.
     * Each item has a name and potentially a description.
     */

    public enum TYPE {
        MEAT, FRUITS, CONDIMENTS, VEGETABLES, OTHERS, TOILET, KITCHEN
    }

    /**
     * {@code Item} is the local subclass of the class {@link GroceryList}.
     * Used to model an item of the list. Its local variables are:
     * <p> {@link String} description </p>
     * <p> {@link String} name </p>
     * <p> {@link TYPE} type </p>
     */
    public static class Item {
        public String description;
        public String name;
        public TYPE type;

        /**
         * Constructor for items that can be added to the list.
         * They will be uniquely identified by the name.
         * When created initially, the default option is not having
         * any description. We can change the description later on (if needed).
         */
        public Item(String name, TYPE type) {
            this.name = name;
            this.description = "-";
            this.type = type;
        }

        /**
         * Gets the description.
         * @return the description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * Gets the name.
         * @return the name
         */
        public String getName() {
            return this.name;
        }

        /**
         * Gets the type.
         * @return the type
         */
        public TYPE getType() {
            return this.type;
        }

        /**
         * Sets the type.
         * @param type the type to set
         */
        public void setType(TYPE type) {
            this.type = type;
        }

        /**
         * Setter class for description. So you can change the description of existing chores.
         */
        public void setDescription(String description) {
            if (description.length() > 30) {
                throw new IllegalArgumentException("Description exceeds 30 characters");
            }
            this.description = description;
        }
    }
}

/*
grocery_listXXXXXX.csv :
item, price, completed?
 */
