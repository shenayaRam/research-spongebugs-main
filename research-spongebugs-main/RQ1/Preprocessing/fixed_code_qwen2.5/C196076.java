package com.sorald;

import java.util.Arrays;

/**
 * Represents a flower.
 */
class Flower {
    /**
     * The name of the flower.
     */
    private String name;

    /**
     * Private constructor to hide the implicit public one.
     * @param name The name of the flower.
     */
    private Flower(String name) {
        this.name = name;
    }

    // Getter for the name
    public String getName() {
        return name;
    }

    // Setter for the name
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Returns a string representation of the flower.
     */
    @Override
    public String toString() {
        return "Flower{" +
                "name='" + name + '\'' +
                '}';
    }
}

/**
 * Represents a garden.
 */
class Garden {
    /**
     * The list of flowers in the garden.
     */
    private Flower[] flowers;

    /**
     * Initializes the garden with the given number of flowers.
     * @param numFlowers The number of flowers to initialize.
     */
    public Garden(int numFlowers) {
        this.flowers = new Flower[numFlowers];
        Arrays.fill(flowers, null);
    }

    // Method to add a flower to the garden
    public void addFlower(Flower flower) {
        if (flower == null) {
            throw new IllegalArgumentException("Cannot add null flower");
        }
        flowers[flowers.length - 1] = flower;
    }

    // Method to remove a flower from the garden
    public void removeFlower(int index) {
        if (index < 0 || index >= flowers.length) {
            throw new IndexOutOfBoundsException("Index out of bounds");
        }
        flowers[index] = null;
    }

    // Getter for the number of flowers in the garden
    public int getNumFlowers() {
        return flowers.length;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < flowers.length; i++) {
            if (flowers[i] != null) {
                sb.append(flowers[i]);
                if (i < flowers.length - 1) {
                    sb.append(", ");
                }
            }
        }
        return sb.toString();
    }

    /**
     * Main method to test the Garden class.
     */
    public static void main(String[] args) {
        Garden garden = new Garden(3);
        garden.addFlower(new Flower("Rose"));
        garden.addFlower(new Flower("Tulip"));
        garden.addFlower(new Flower("Daisy"));

        System.out.println(garden); // Output: Flower{Rose, Tulip, Daisy}
    }
}