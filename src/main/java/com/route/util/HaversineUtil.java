package com.route.util;

import com.route.model.Location;

public class HaversineUtil {

    private static final double EARTH_RADIUS = 6371;
    private static final double SPEED_KMPH = 20;

    public static double travelTimeMinutes(Location a, Location b) {

        double latDistance = Math.toRadians(b.getLatitude() - a.getLatitude());
        double lonDistance = Math.toRadians(b.getLongitude() - a.getLongitude());

        double value = Math.sin(latDistance / 2) * Math.sin(latDistance / 2)
                + Math.cos(Math.toRadians(a.getLatitude()))
                * Math.cos(Math.toRadians(b.getLatitude()))
                * Math.sin(lonDistance / 2) * Math.sin(lonDistance / 2);

        double c = 2 * Math.atan2(Math.sqrt(value), Math.sqrt(1 - value));

        double distance = EARTH_RADIUS * c;

        double hours = distance / SPEED_KMPH;

        return hours * 60;
    }
}