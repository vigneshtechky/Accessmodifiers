package com.learning.SmartHomeManagement;

public class Main {


    public static void main(String[] args) {

        // Step 1: Create SmartBulb object
        SmartBulb bulb = new SmartBulb(
                "BULB-101",
                "Living Room Bulb",
                12.0
        );

        // Step 2: Display initial device details
        System.out.println("===== Initial Device Details =====");

        bulb.displayDetails();

        // Step 3: Turn ON the device
        System.out.println("\n===== Turn ON Device =====");

        bulb.turnOn();

        System.out.println("Current Status: " + bulb.getStatus());

        // Step 4: Call DeviceControl default method
        System.out.println("\n===== Restart Device =====");

        bulb.restart();

        // Step 5: Turn OFF the device
        System.out.println("\n===== Turn OFF Device =====");

        bulb.turnOff();

        System.out.println("Current Status: " + bulb.getStatus());

        // Step 6: Call EnergyMonitor default methods
        System.out.println("\n===== Energy Information =====");

        bulb.showEnergyInfo();

        System.out.println(
                "Double Power Consumption: "
                        + bulb.getPowerConsumption() *2  + " Watts"
        );

        // Step 7: Test interface static method
        System.out.println("\n===== Device ID Validation =====");

        System.out.println(
                "Valid Device ID: "
                        + DeviceControl.isValidDeviceId("BULB-101")
        );

        System.out.println(
                "Empty Device ID: "
                        + DeviceControl.isValidDeviceId("")
        );

        System.out.println(
                "Null Device ID: "
                        + DeviceControl.isValidDeviceId(null)
        );

        // Step 8: Access interface constant
        System.out.println("\n===== Interface Constant =====");

        System.out.println(
                "Maximum Device Name Length: "
                        + DeviceControl.MAX_DEVICE_NAME_LENGTH
        );
    }
}


