package com.route.controller;

import com.route.model.RoutePlan;
import com.route.service.*;
import com.route.model.RouteRequest;

import com.route.service.RouteService;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/routes")
public class RouteController {

	 private final RouteServiceFactory serviceFactory;

    public RouteController(RouteServiceFactory serviceFactory) {
        this.serviceFactory = serviceFactory;
    }
	    
    @PostMapping("/optimize")
    public RoutePlan optimizeRoute(@RequestBody RouteRequest request) {
    	
    	 RouteService service = serviceFactory.getService(request.getStrategy());

        return service.optimize(
                request.getStartLocation(),
                request.getOrders()
        );
    }
}