package com.learning.SmartHomeManagement;

public class SmartBulb implements DeviceControl, EnergyMonitor {


    // Instance variables
    private String deviceId;
    private String deviceName;
    private double powerInWatts;
    private boolean isOn = false;

    // Constructor
    public SmartBulb(String deviceId, String deviceName,
                     double powerInWatts) {

        this.deviceId = deviceId;
        this.deviceName = deviceName;
        this.powerInWatts = powerInWatts;
    }

    // Implementing DeviceControl methods

    @Override
    public void turnOn() {

        isOn = true;
        System.out.println("Smart Bulb is turned ON.");
    }

    @Override
    public void turnOff() {

        isOn = false;
        System.out.println("Smart Bulb is turned OFF.");
    }

    @Override
    public String getStatus() {

        if (isOn) {
            return "ON";
        } else {
            return "OFF";
        }
    }

    // Implementing EnergyMonitor method

    @Override
    public double getPowerConsumption() {

        return powerInWatts;
    }

    // Display device details

    public void displayDetails() {

        System.out.println("Device ID: " + deviceId);
        System.out.println("Device Name: " + deviceName);
        System.out.println("Power: " + powerInWatts + " Watts");
        System.out.println("Status: " + getStatus());
    }
}



