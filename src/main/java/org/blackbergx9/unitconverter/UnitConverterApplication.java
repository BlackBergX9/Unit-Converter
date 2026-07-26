package org.blackbergx9.unitconverter;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class UnitConverterApplication {

    public static void main(String[] args) {
        SpringApplication.run(UnitConverterApplication.class, args);
    }
/*

    { "value": 10, "from": "MILE", "to": "KILOMETER", "category": "LENGTH" }

    Length: millimeter, centimeter, meter, kilometer, inch, foot, yard, mile.

    Weight: milligram, gram, kilogram, ounce, pound.

    Temperature: Celsius, Fahrenheit, Kelvin.


*/

}
