package com.route.service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

import com.route.model.Location;
import com.route.model.Order;
import com.route.model.RoutePlan;

public interface RouteService {
	
	RoutePlan optimize(Location startLocation, List<Order> orders);
        

}
