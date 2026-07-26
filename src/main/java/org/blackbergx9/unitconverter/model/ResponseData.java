package org.blackbergx9.unitconverter.model;

public class ResponseData {

    private double input;
    private String from;

    private String to;
    private double output;

    public ResponseData(double input, String from, String to, double output) {
        this.input = input;
        this.from = from;
        this.to = to;
        this.output = output;
    }

    public double getInput() {
        return input;
    }

    public void setInput(double input) {
        this.input = input;
    }

    public String getFrom() {
        return from;
    }

    public void setFrom(String from) {
        this.from = from;
    }

    public double getOutput() {
        return output;
    }

    public void setOutput(double output) {
        this.output = output;
    }

    public String getTo() {
        return to;
    }

    public void setTo(String to) {
        this.to = to;
    }
}
