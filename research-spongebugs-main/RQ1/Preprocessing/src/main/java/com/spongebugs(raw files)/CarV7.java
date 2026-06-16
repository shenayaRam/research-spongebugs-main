package com.sorald;


public class CarV7 {

    private int eMiles;
    private int sMiles;

    private double gallons;
    private double pricePerGallon;

    private String carType;

    public CarV7(String carType, int sMiles, int eMiles, 
            double gallons, double pricePerGallon) {
        this.carType = carType;
        this.sMiles = sMiles;
        this.eMiles = eMiles;
        this.gallons = gallons;
        this.pricePerGallon = pricePerGallon;
    }

    public int calcDistance() {
        return eMiles - sMiles;
    }

    public double calcMPG() {
        return (double) calcDistance() / gallons;
    }

    public double calcGPM() {
        return gallons / calcDistance();
    }

    public double totalCost() {
        return gallons * pricePerGallon;
    }

    public int geteMiles() {
        return eMiles;
    }

    public int getsMiles() {
        return sMiles;
    }

    public double getGallons() {
        return gallons;
    }

    public double getPricePerGallon() {
        return pricePerGallon;
    }

    public String getCarType() {
        return carType;
    }

}

