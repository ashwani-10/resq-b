package com.example.ResQ.dtos;

public class TokenDto {
    String accessToken;
    String refreshToken;
    boolean isUserExists;

    public TokenDto(String accessToken,
                    String refreshToken,
                    boolean isUserExists) {
        this.accessToken = accessToken;
        this.refreshToken = refreshToken;
        this.isUserExists = isUserExists;
    }

    public TokenDto() {
    }

    public boolean isUserExists() {
        return isUserExists;
    }

    public void setUserExists(boolean userExists) {
        isUserExists = userExists;
    }

    public String getAccessToken() {
        return accessToken;
    }

    public void setAccessToken(String accessToken) {
        this.accessToken = accessToken;
    }

    public String getRefreshToken() {
        return refreshToken;
    }

    public void setRefreshToken(String refreshToken) {
        this.refreshToken = refreshToken;
    }
}
