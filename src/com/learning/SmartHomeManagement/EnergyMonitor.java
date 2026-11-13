package com.learning.SmartHomeManagement;

public interface EnergyMonitor {
    //Abstract Method
    double getPowerConsumption();


    //Default method
    default void showEnergyInfo() {
        System.out.println("Energy monitor is enabled.");
    }
}
