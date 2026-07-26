package org.blackbergx9.unitconverter.service;

import org.blackbergx9.unitconverter.model.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class UnitService {

    public ResponseEntity<ResponseData> convert(RequestData data) {

        double value = data.getValue();
        String from = data.getFrom().toUpperCase();
        String to = data.getTo().toUpperCase();
        String category = data.getCategory().toUpperCase();

        Double output = switch(category) {
            case "LENGTH" -> convertLength(value, from, to);
            case "WEIGHT" -> convertWeight(value, from, to);
            case "TEMPERATURE" -> convertTemperature(value, from, to);
            default -> null;
        };

        if(output != null) {
            ResponseData responseData = new ResponseData(value, from, to, output);
            return new ResponseEntity<ResponseData>(responseData, HttpStatus.OK);
        }

        return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
    }



    private static double convertLength(double value, String from, String to)
    {
        double v1 = LengthUnits.valueOf(from).getValue();
        double v2 = LengthUnits.valueOf(to).getValue();


        return value * (v1 / v2);

    }

    private static double convertWeight(double value, String from, String to) throws IllegalArgumentException
    {

        double v1 = WeightUnits.valueOf(from).getValue();
        double v2 = WeightUnits.valueOf(to).getValue();

        return value * (v1 / v2);

    }

    private static double convertTemperature(double value, String from, String to) throws IllegalArgumentException
    {

        double celsius = TemperatureUnits.valueOf(from).toCelsius(value);

        return TemperatureUnits.valueOf(to).fromCelsius(celsius);


    }

}
