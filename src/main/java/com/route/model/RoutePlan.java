package com.route.model;

import java.util.List;

public class RoutePlan {

    private double totalTimeMinutes;
    private List<RouteStep> steps;

    public RoutePlan(double totalTimeMinutes, List<RouteStep> steps) {
        this.totalTimeMinutes = totalTimeMinutes;
        this.steps = steps;
    }

    public double getTotalTimeMinutes() {
        return totalTimeMinutes;
    }

    public List<RouteStep> getSteps() {
        return steps;
    }
}