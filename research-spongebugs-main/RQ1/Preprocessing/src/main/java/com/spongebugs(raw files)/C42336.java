package com.sorald;
public class C42336{
public enum Enumss {

    EMPLOYEE("Employee.class"),
    BOARDING("Boarding.class"),
    ADDRESS("Address.class"),
    SALARY("Salary.class");

    private String value;

    private Enumss(String s){
        this.value = s;
    }

    public String getValue() {
        return value;
    }

}

}
