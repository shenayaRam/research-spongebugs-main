package com.sorald;
public class C4675{
public enum Grades {
    APLUS("A+", 4.33),
    A("A",4.00);

    private String label;
    private double value;
    private Grades(String label,double value){
        this.label = label;
        this.value = value;
    }

    public double getValue() {
        return value;
    }

    public static Grades getByLabel(String label){
        for(Grades grades : values()){
            if(grades.label.equals(label)){
                return grades;
            }
        }
        throw new IllegalArgumentException("Incorrect Label");
    }

}

}
