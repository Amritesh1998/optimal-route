package com.route.model;

public class RouteStep {

    private String description;
    private double arrivalTimeMinutes;

    public RouteStep(String description, double arrivalTimeMinutes) {
        this.description = description;
        this.arrivalTimeMinutes = arrivalTimeMinutes;
    }

    public String getDescription() {
        return description;
    }

    public double getArrivalTimeMinutes() {
        return arrivalTimeMinutes;
    }
}