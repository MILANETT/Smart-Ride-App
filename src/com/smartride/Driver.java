package com.smartride;

public class Driver implements Verifiable {
    private String driverId;
    private String name;
    private boolean isAvailable;
    private Vehicle vehicle;

    public Driver(String driverId, String name, boolean isAvailable) {
        this.driverId = driverId;
        this.name = name;
        this.isAvailable = isAvailable;
        this.vehicle = new Vehicle("Toyota Prius", "KAA 123X");
    }
    public class Vehicle{
        private String model;
        private String licensePlate;
        public Vehicle(String model, String licensePlate) {
            this.model = model;
            this.licensePlate = licensePlate;
        }
    }

    public void setDriverId(String driverId) {
        this.driverId = driverId;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setIsAvailable(boolean isAvailable) {
        this.isAvailable = isAvailable;
    }

    public String getDriverId() {
        return driverId;
    }
    public String getName() {
        return name;
    }
    public boolean isAvailable() {
        return isAvailable;
    }
}
