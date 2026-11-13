package com.learning.SmartHomeManagement;

public interface DeviceControl {

    //Interface constant
    int MAX_DEVICE_NAME_LENGTH = 30;

    //100 percent abstraction acheived throguh interface
    //Abstract mathods
    void turnOn();

    void turnOff();

    String getStatus();

    //DefaultMethod
    default void restart() {
        System.out.println("Device is restarting....");

    }

    //Static method
    static boolean isValidDeviceId(String deviceId) {
        return deviceId != null && !deviceId.trim().isEmpty();

    }

}
