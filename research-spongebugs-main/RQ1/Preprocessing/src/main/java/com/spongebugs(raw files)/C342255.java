package com.sorald;
public class C342255{
enum Scales{
    CELSIUS {
        @Override
        double toCelsius(final double temperature) {
            return temperature;
        }

        @Override
        double fromCelsius(final double temperature) {
            return temperature;
        }
    },
    KELVIN {
        @Override
        double toCelsius(final double temperature) {
            return 273.15 + temperature;
        }

        @Override
        double fromCelsius(final double temperature) {
            return temperature-273.15;
        }
    },
    FAHRENHEIT {
        @Override
        double toCelsius(final double temperature) {
            return (temperature-32) * 5/9;
        }

        @Override
        double fromCelsius(final double temperature) {
            return temperature * 9/5 + 32;
        }
    };

    abstract double toCelsius(double temperature);

    abstract double fromCelsius(double temperature);
}

}
