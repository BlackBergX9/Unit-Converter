package org.blackbergx9.unitconverter.model;

public enum LengthUnits {

    METER(1),
    MILLIMETER(0.001),
    CENTIMETER(0.01),
    KILOMETER(1000),
    INCH(0.0254),
    FOOT(0.3048),
    YARD(0.9144),
    MILE(1609.344);



    private final double value;

    LengthUnits(double n)
    {
        this.value = n;
    }

    public double getValue(){
        return this.value;
    }
}
