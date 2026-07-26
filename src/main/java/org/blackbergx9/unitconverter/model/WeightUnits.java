package org.blackbergx9.unitconverter.model;

public enum WeightUnits {

    GRAM(1),
    MILLIGRAM(0.001),
    KILOGRAM(1000),
    OUNCE(28.3495),
    POUND(453.592);


    private final double value;

    WeightUnits(double n) {
        this.value = n;
    }

    public double getValue()
    {
        return this.value;
    }



}
