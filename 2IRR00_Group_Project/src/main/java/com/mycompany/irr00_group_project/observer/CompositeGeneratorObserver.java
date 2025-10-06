package com.mycompany.irr00_group_project.observer;

import java.util.ArrayList;
import java.util.List;

/**
 * A composite observer that distributes events to all registered observers.
 * @param <A> Type of generator.
 */
public class CompositeGeneratorObserver<A> implements GeneratorObserver<A> {

    /**
     * List of observers.
     */
    private final List<GeneratorObserver<A>> observers;

    /**
     * Creates an empty list of observers.
     */
    public CompositeGeneratorObserver() {
        observers = new ArrayList<>();
    }

    /**
     * Adds a new given observer to the list.
     * @param observer observer to be added.
     */
    public void add(GeneratorObserver<A> observer) {
        if (observer == null) {
            throw new NullPointerException("Given observer is null");
        }
        observers.add(observer);
    }

    /**
     * Removes an observer from the list.
     * @param observer given observer to be removed.
     */
    public void remove(GeneratorObserver<A> observer) {
        if (observer == null) {
            throw new NullPointerException("Given observer is null");
        }
        observers.remove(observer);
    }

    /**
     * Distributes notification to all registered observers.
     * @param generator the sending generator.
     */
    @Override
    public void objectGenerated(Generator<A> generator) {
        for (GeneratorObserver<A> observer : observers) {
            observer.objectGenerated(generator);
        }
    }
}
