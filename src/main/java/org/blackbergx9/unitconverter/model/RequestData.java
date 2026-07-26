package org.blackbergx9.unitconverter.model;

public class RequestData {

//    { "value": 10, "from": "MILE", "to": "KILOMETER", "category": "LENGTH" }

    private double value;
    private String from;
    private String to;
    private String category;

    public RequestData(double value, String from, String to, String category) {
        this.value = value;
        this.from = from;
        this.to = to;
        this.category = category;
    }

    public double getValue() {
        return value;
    }

    public void setValue(double value) {
        this.value = value;
    }

    public String getFrom() {
        return from;
    }

    public void setFrom(String from) {
        this.from = from;
    }

    public String getTo() {
        return to;
    }

    public void setTo(String to) {
        this.to = to;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }
}
