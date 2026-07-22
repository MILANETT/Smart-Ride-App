package com.smartride;

import java.util.ArrayList;
import java.util.Hashtable;

public class RideManager {
    Hashtable<String, Driver> drivers = new Hashtable<>();
    ArrayList<String> rideIds =  new ArrayList<>();

    public void addDriver(Driver driver) {
        drivers.put(driver.getDriverId(), driver);
    }
    public synchronized void bookRide(String rideId, String driverId) {
        Driver driver = drivers.get(driverId);

        if (driver != null && driver.isAvailable()) {
            driver.setIsAvailable(false);
            rideIds.add(rideId);
            System.out.println("Ride booked successfully!");
        } else {
            System.out.println("Booking Failed: Driver unavailable.");
        }
    }
}
