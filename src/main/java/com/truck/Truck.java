package com.truck;

public class Truck {
    private String model;
    private String engine;
    private int year;

    public Truck(String model, String engine, int year) {
        this.model = model;
        this.engine = engine;
        this.year = year;
    }

    public String getModel()  { return model; }
    public String getEngine() { return engine; }
    public int    getYear()   { return year; }
}
