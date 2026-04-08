package com.bustracker.bus_tracker.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.Point;
import org.locationtech.jts.geom.PrecisionModel;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "registros")
public class Registro {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    @CreationTimestamp
    private LocalDateTime savingDate;

    private LocalDateTime measuringDate;

    private String senderId;
    private String busRoute;//principal ou direto

    private Double latitude;
    private Double longitude;

    @JsonIgnore
    @Column(columnDefinition = "geometry(Point,4326)")
    private Point localizacao;

    private Double gpsPrecision,gpsBearing,velocity;


    public LocalDateTime getMeasuringDate() {
        return measuringDate;
    }

    public void setMeasuringDate(LocalDateTime measuring_date) {
        this.measuringDate = measuring_date;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public LocalDateTime getSavingDate() {
        return savingDate;
    }

    public void setSavingDate(LocalDateTime data_criacao) {
        this.savingDate = data_criacao;
    }

    public String getSenderId() {
        return senderId;
    }

    public void setSenderId(String senderId) {
        this.senderId = senderId;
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

    public Double getGpsPrecision() {
        return gpsPrecision;
    }

    public void setGpsPrecision(Double gpsPrecision) {
        this.gpsPrecision = gpsPrecision;
    }

    public Double getGpsBearing() {
        return gpsBearing;
    }

    public void setGpsBearing(Double gpsBearing) {
        this.gpsBearing = gpsBearing;
    }

    public Double getVelocity() {
        return velocity;
    }

    public void setVelocity(Double velocity) {
        this.velocity = velocity;
    }

    public Point getLocalizacao() {
        return localizacao;
    }

    public void setLocalizacao(Point localizacao) {
        this.localizacao = localizacao;
    }

    @Override
    public String toString() {
        return "Registros{" +
                "id=" + id +
                ", data_criacao=" + savingDate +
                ", senderId='" + senderId + '\'' +
                ", busRoute='" + busRoute + '\'' +
                ", latitude=" + latitude +
                ", longitude=" + longitude +
                ", gpsPrecision=" + gpsPrecision +
                ", gpsBearing=" + gpsBearing +
                ", velocity=" + velocity +
                '}';
    }
}
