package com.yurii.pavlenko;

/**
 * A type-safe container that uses Generics to store items of a specific type.
 * @param <T> the type of element maintained by this box
 */
public class SmartBox<T> {
    // Private field of generic type T
    private T contents;

    /**
     * Stores an item of type T in the box.
     * @param item the item to be stored
     */
    public void store(T item) {
        this.contents = item;
    }

    /**
     * Retrieves the stored item with its original type preserved.
     * @return the contents of the box
     */
    public T getContents() {
        return contents;
    }
}