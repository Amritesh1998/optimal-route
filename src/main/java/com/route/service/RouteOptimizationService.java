package com.route.service;

import com.route.model.*;
import com.route.util.HaversineUtil;
import org.springframework.stereotype.Service;
import java.util.*;

@Service("optimal")
public class RouteOptimizationService implements RouteService{

	@Override
    public RoutePlan optimize(Location startLocation, List<Order> orders) {
        return findBestRoute(startLocation, 0.0, new HashSet<>(), new HashSet<>(), new ArrayList<>(), orders);
    }

    private RoutePlan findBestRoute(Location currentLocation, 
                                    double currentTime, 
                                    Set<String> pickedUp, 
                                    Set<String> delivered, 
                                    List<RouteStep> currentSteps, 
                                    List<Order> orders) {
        
        // Base Case: All orders delivered
        if (delivered.size() == orders.size()) {

            return new RoutePlan(currentTime, new ArrayList<>(currentSteps));
        }

        RoutePlan bestPlan = null;
        double minTotalTime = Double.MAX_VALUE;

        for (Order order : orders) {
            String orderId = order.getId();

            //Pickup order
            if (!pickedUp.contains(orderId)) {
                double travelTime = HaversineUtil.travelTimeMinutes(currentLocation, order.getRestaurant());
                double arrivalTime = currentTime + travelTime;
                double departureTime = Math.max(arrivalTime, order.getPreparationTimeMinutes());

                currentSteps.add(new RouteStep("Pickup order " + orderId + " at " + order.getRestaurant().getName(), departureTime));
                pickedUp.add(orderId);

                RoutePlan result = findBestRoute(order.getRestaurant(), departureTime, pickedUp, delivered, currentSteps, orders);
                
                
                if (result != null && result.getTotalTimeMinutes() < minTotalTime) {
                    minTotalTime = result.getTotalTimeMinutes();
                    bestPlan = result;
                }
               
                pickedUp.remove(orderId);
                currentSteps.remove(currentSteps.size() - 1);
            }

            //Deliver order
            if (pickedUp.contains(orderId) && !delivered.contains(orderId)) {
                double travelTime = HaversineUtil.travelTimeMinutes(currentLocation, order.getConsumer());
                double arrivalTime = currentTime + travelTime;

                currentSteps.add(new RouteStep("Deliver order " + orderId + " to " + order.getConsumer().getName(), arrivalTime));
                delivered.add(orderId);

                RoutePlan result = findBestRoute(order.getConsumer(), arrivalTime, pickedUp, delivered, currentSteps, orders);
                
                if (result != null && result.getTotalTimeMinutes() < minTotalTime) {
                    minTotalTime = result.getTotalTimeMinutes();
                    bestPlan = result;
                }
                
                delivered.remove(orderId);
                currentSteps.remove(currentSteps.size() - 1);
            }
        }

        return bestPlan;
    }
}