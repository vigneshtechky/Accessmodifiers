package com.learning.SmartHomeManagement;

public interface EnergyMonitor {
    //Abstract Method
    double getPowerConsumption();

    //Default Method
    default double getDoublePower() {
        return getPowerConsumption() * 2;
    }

    //Default method
    default void showEnergyInfo() {
        System.out.println("Energy monitor is enabled.");
    }
}
