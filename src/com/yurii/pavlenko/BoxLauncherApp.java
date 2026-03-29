package com.yurii.pavlenko;

/**
 * Entry point for demonstrating generic SmartBox operations.
 */
public class BoxLauncherApp {

    public static void main(String[] args) {
        // Create a box specifically for Integers
        // Note: The diamond operator <> infers the type from the left side
        SmartBox<Integer> intBox = new SmartBox<>();

        // Store the number 42 (Autoboxing converts int to Integer)
        intBox.store(42);

        // Retrieve the value directly as an Integer (No casting needed!)
        Integer value = intBox.getContents();

        // Print the result
        System.out.println(value);
    }
}