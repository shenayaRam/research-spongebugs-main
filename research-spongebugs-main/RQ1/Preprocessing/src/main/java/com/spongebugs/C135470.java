package com.sorald;
public class C135470{
private static final String[] DIRECTIONS = {
    "N", "NNE", "NE", "ENE", "E", "ESE", "SE", "SSE",
    "S", "SSW", "SW", "WSW", "W", "WNW", "NW", "NNW"
};

String degreeToName(double degree) {
    int corner = (int)((degree + 11.25) / 22.5) % 16; // Or % DIRECTIONS.length
    return DIRECTIONS[corner];
}

String degreeToRange(double degree) {
    int corner = (int)((degree + 11.25) / 22.5) % 16; // Or % DIRECTIONS.length
    double lowerBound = corner * 22.5 - 11.25 + (corner == 0 ? 360 : 0);
    double upperBound = corner * 22.5 + 11.25;
    return String.format("%.2f - %.2f", lowerBound, upperBound);
}

}
