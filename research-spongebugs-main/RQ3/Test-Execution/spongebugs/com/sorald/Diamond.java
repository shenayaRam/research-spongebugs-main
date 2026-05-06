package com.sorald;


import java.util.ArrayList;
import java.util.List;

public class Diamond {
    final List<String> rows;


    public static void main(String[] args) {
        System.out.println(new Diamond(10));
    }

    public Diamond(int width) {
        this.rows = new ArrayList<>();
        for (int stars = 1; stars <= width; stars++) {
            // add all rows, start from the middle and build around it
            addRows(stars, width);
        }
    }

    private void addRows(int stars, int width) {
        String row = generateRow(stars, width);
        // add on top
        this.rows.add(0, row);
        if (stars > 1) {
            // add to bottom
            this.rows.add(row);
        }
    }

    private String generateRow(int stars, int width) {
        StringBuilder row = new StringBuilder("");
        int spaces = width - stars;
        for (int j = 0; j < stars; j++) {
            row.append("*");
        }
        for (int j = 0; j < spaces; j++) {
            row.append("  ");
        }
        for (int j = 0; j < stars; j++) {
            row.append("*");
        }
        return row.toString();
    }

    @Override
    public String toString() {
        StringBuilder diamond = new StringBuilder("");
        for (String row : rows) {
            diamond.append(row.toString() + System.lineSeparator());
        }
        return diamond.toString();
    }
}

