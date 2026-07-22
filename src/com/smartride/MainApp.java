package com.smartride;

public class MainApp {
    public static void main(String[] args) {
        RideManager manager = new RideManager();

        Driver driver1 = new Driver("D101", "John", true);
        manager.addDriver(driver1);

        MoblieButton bookRideButton = new MoblieButton();
        bookRideButton.setOnClickListener(new OnClickListener() {
            @Override
            public void onClick(){
                Thread t = new Thread(() -> {
                    manager.bookRide("R001", "D101");
                });
                t.start();

                try {
                    t.join();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });
    }
}
