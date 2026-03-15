package com.route.service;

import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class RouteServiceFactory {

    private final Map<String, RouteService> services;

    public RouteServiceFactory(Map<String, RouteService> services) {
        this.services = services;
    }

    public RouteService getService(String strategy) {
        return services.getOrDefault(strategy, services.get("basic"));
    }
}