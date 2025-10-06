package com.mycompany.irr00_group_project.observer;

/**
 * Generic interface to be implemented by generators, that can be used be {@code A} objects.
 *
 * @param <A> Type of data items generated.
 */
public interface Generator<A> {
    /**
     * Sets the observer.
     * @param observer the observer that is setted.
     */
    void setObserver(GeneratorObserver<A> observer);

    /**
     * Gets the current data.
     * @return Current data as {@link String}.
     */
    A getObject();
}
