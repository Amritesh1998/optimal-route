package com.route.model;

public class Order {

    private String id;
    private Location restaurant;
    private Location consumer;
    private double preparationTimeMinutes;

    public Order() {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Location getRestaurant() {
        return restaurant;
    }

    public void setRestaurant(Location restaurant) {
        this.restaurant = restaurant;
    }

    public Location getConsumer() {
        return consumer;
    }

    public void setConsumer(Location consumer) {
        this.consumer = consumer;
    }

    public double getPreparationTimeMinutes() {
        return preparationTimeMinutes;
    }

    public void setPreparationTimeMinutes(double preparationTimeMinutes) {
        this.preparationTimeMinutes = preparationTimeMinutes;
    }
}