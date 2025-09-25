package com.example.ResQ.dtos;

public class IdTokenDto {
    String token;

    public IdTokenDto(String token) {
        this.token = token;
    }

    public IdTokenDto() {
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }
}
