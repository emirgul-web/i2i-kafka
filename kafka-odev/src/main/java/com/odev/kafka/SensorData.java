package com.odev.kafka;

public class SensorData {
    private String sensorId;
    private double temperature;

    // Boş constructor (JSON dönüşümleri için gerekli)
    public SensorData() {
    }

    // Parametreli constructor
    public SensorData(String sensorId, double temperature) {
        this.sensorId = sensorId;
        this.temperature = temperature;
    }

    // Getters ve Setters
    public String getSensorId() {
        return sensorId;
    }

    public void setSensorId(String sensorId) {
        this.sensorId = sensorId;
    }

    public double getTemperature() {
        return temperature;
    }

    public void setTemperature(double temperature) {
        this.temperature = temperature;
    }

    // Konsola güzel yazdırabilmek için toString metodu
    @Override
    public String toString() {
        return "SensorData{sensorId='" + sensorId + "', temperature=" + temperature + "}";
    }
}