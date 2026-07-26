package org.blackbergx9.unitconverter.model;

public enum TemperatureUnits {


    CELSIUS
    {
        @Override
        public double toCelsius(double value)
        {
            return value;
        }

        @Override
        public double fromCelsius(double value)
        {
            return value;
        }
    },

    FAHRENHEIT
    {
        @Override
        public double toCelsius(double value)
        {
            return (value-32)*((double) 5/9);
        }

        @Override
        public double fromCelsius(double value)
        {
            return value*((double) 9/5)+32;
        }
    },
    KELVIN
    {
        @Override
        public double toCelsius(double value)
        {
            return value-273.15;
        }

        @Override
        public double fromCelsius(double value)
        {
            return value+273.15;
        }
    };


    public abstract double toCelsius(double value);
    public abstract double fromCelsius(double value);



}
