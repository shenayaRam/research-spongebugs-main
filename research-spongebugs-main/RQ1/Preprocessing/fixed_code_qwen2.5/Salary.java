package com.sorald;
public class Salary {
    private static final long MAX_SALARY = Long.MAX_VALUE;

    /**
     * Create highest possible salary of the given name
     */
    public Salary(String name) {
        this(name, MAX_SALARY);
    }

    /**
      * Create a Salary of the given name and value
      */
    public Salary(String name, long salary) {
        // TODO add null and integrity checks
        this.name = name;
        this.salary = Math.max(salary, 0L); // Ensure salary is non-negative
    }
}