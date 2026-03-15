package com.route.service;

import com.route.model.*;
import com.route.util.HaversineUtil;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service("basic")
public class RouteBasicService implements RouteService{

	//Location model contains Name and Lat/Long values
	@Override
    public RoutePlan optimize(Location startLocation, List<Order> orders) {

        Location currentLocation = startLocation;
        double currentTime = 0;

        List<RouteStep> steps = new ArrayList<>();

        for (Order order : orders) {

            //pickup
        	double travelToRestaurant =
                    HaversineUtil.travelTimeMinutes(currentLocation, order.getRestaurant());

            currentTime += travelToRestaurant;

            if (currentTime < order.getPreparationTimeMinutes()) {
                currentTime = order.getPreparationTimeMinutes();
            }

            steps.add(new RouteStep(
                    "Pickup order " + order.getId() +
                            " at " + order.getRestaurant().getName(),
                    currentTime));

            //delivery
            double travelToCustomer =
                    HaversineUtil.travelTimeMinutes(order.getRestaurant(), order.getConsumer());

            currentTime += travelToCustomer;

            steps.add(new RouteStep(
                    "Deliver order " + order.getId() +
                            " to " + order.getConsumer().getName(),
                    currentTime));

            currentLocation = order.getConsumer();
        }

        return new RoutePlan(currentTime, steps);
    }
}