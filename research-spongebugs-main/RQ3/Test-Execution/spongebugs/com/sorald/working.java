package com.sorald;
public class working {

    private static final String FAHRENHEIT = " Fahrenheit, ";
    private static final String NEWTON = " Newton";
    private static final String CELISUS_AND = " Celisus, and ";


    public static void main(String[] args) {
        temperature freezing = new temperature(32,0,0);
        temperature boiling = new temperature(212,100,33);
        temperature human = new temperature(98.6,37,12.21);

        System.out.println("water freezes at " + freezing.getFahrenheit() + FAHRENHEIT + freezing.getCelsius() + CELISUS_AND + freezing.getNewton() + NEWTON);
        System.out.println("water boils at " + boiling.getFahrenheit() + FAHRENHEIT + boiling.getCelsius() + CELISUS_AND + boiling.getNewton() + NEWTON);
        System.out.println("human body temperature is " + human.getFahrenheit() + FAHRENHEIT + human.getCelsius() + CELISUS_AND + human.getNewton() + NEWTON);

    }
} 

class temperature {
    public temperature (double f, double b, double h) {
        Fahrenheit = f; // <==== ADD?
        Celsius = b; // <==== ADD?
        Newton = h; // <==== ADD?
    }
    double Fahrenheit;
    double Celsius;
    double Newton;
    public void setTemp(double Fahrenheit, double Celsius, double Newton){
        setFahrenheit(Fahrenheit);
        setCelsius(Celsius);
        setNewton(Newton);
    }

    public double getNewton() {
        return Newton;
    }
    public double getCelsius() {
        return Celsius;
    }
    public double getFahrenheit() {
        return Fahrenheit;
    }
    public void setFahrenheit(double Fahrenheittemp){
        Fahrenheit = Fahrenheittemp;
    }
    public void setCelsius(double Celsiustemp){
        Celsius = Celsiustemp;
    }
    public void setNewton(double Newtontemp){
        Newton = Newtontemp;
    }
}

