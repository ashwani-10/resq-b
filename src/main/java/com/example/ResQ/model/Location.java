package com.example.ResQ.model;

import jakarta.persistence.*;

import java.util.UUID;
import org.locationtech.jts.geom.Point;

@Entity
public class Location {
    @Id
    UUID id;

    private double latitude;
    private double longitude;

    @Column(columnDefinition = "geography(Point,4326)")
    private Point geoPoint;

    @OneToOne
    @MapsId
    @JoinColumn(name = "id")
    private User user;

    private String fcmToken;

    public Location() {
    }

    public Location(UUID id, double latitude,
                    double longitude, Point geoPoint,
                    User user,String fcmToken) {
        this.id = id;
        this.latitude = latitude;
        this.longitude = longitude;
        this.geoPoint = geoPoint;
        this.user = user;
        this.fcmToken = fcmToken;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public double getLatitude() {
        return latitude;
    }

    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }

    public Point getGeoPoint() {
        return geoPoint;
    }

    public void setGeoPoint(Point geoPoint) {
        this.geoPoint = geoPoint;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public String getFcmToken() {
        return fcmToken;
    }

    public void setFcmToken(String fcmToken) {
        this.fcmToken = fcmToken;
    }
}
