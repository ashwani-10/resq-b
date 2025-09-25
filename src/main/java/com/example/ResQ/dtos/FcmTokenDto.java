package com.example.ResQ.dtos;

public class FcmTokenDto {
    String fcmToken;

    public FcmTokenDto(String fcmToken) {
        this.fcmToken = fcmToken;
    }

    public FcmTokenDto() {
    }

    public String getFcmToken() {
        return fcmToken;
    }

    public void setFcmToke(String fcmToken) {
        this.fcmToken = fcmToken;
    }
}
