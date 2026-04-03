package com.bustracker.bus_tracker;

import java.time.LocalDateTime;

public class BusTrackerDTO {

    private String busRoute;
    private Double latitude;
    private Double longitude;
    private Double gpsBearing;
    private LocalDateTime measuringDate;
    private Byte numberActiveFeeders;

    public BusTrackerDTO(String busRoute, Double latitude, Double longitude, Double gpsBearing, LocalDateTime measuringDate, Byte numberActiveFeeders) {
        this.busRoute = busRoute;
        this.latitude = latitude;
        this.longitude = longitude;
        this.gpsBearing = gpsBearing;
        this.measuringDate = measuringDate;
        this.numberActiveFeeders = numberActiveFeeders;
    }
    public BusTrackerDTO() {
    }

    public String getBusRoute() {
        return busRoute;
    }

    public void setBusRoute(String busRoute) {
        this.busRoute = busRoute;
    }

    public Double getLatitude() {
        return latitude;
    }

    public void setLatitude(Double latitude) {
        this.latitude = latitude;
    }

    public Double getLongitude() {
        return longitude;
    }

    public void setLongitude(Double longitude) {
        this.longitude = longitude;
    }

    public Double getGpsBearing() {
        return gpsBearing;
    }

    public void setGpsBearing(Double gpsBearing) {
        this.gpsBearing = gpsBearing;
    }

    public LocalDateTime getMeasuringDate() {
        return measuringDate;
    }

    public void setMeasuringDate(LocalDateTime measuringDate) {
        this.measuringDate = measuringDate;
    }

    public Byte getNumberActiveFeeders() {
        return numberActiveFeeders;
    }

    public void setNumberActiveFeeders(Byte numberActiveFeeders) {
        this.numberActiveFeeders = numberActiveFeeders;
    }


    @Override
    public String toString() {
        return "BusTrackerDTO{" +
                "busRoute='" + busRoute + '\'' +
                ", latitude=" + latitude +
                ", longitude=" + longitude +
                ", gpsBearing=" + gpsBearing +
                ", measuringDate=" + measuringDate +
                ", numberActiveFeeders=" + numberActiveFeeders +
                '}';
    }
}
