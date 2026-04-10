package com.example.NewToDoMangement.dto;

public class JwtAuthResponse {

    private String accessToekn;
    private String tokenType="Bearer";

    public JwtAuthResponse() {
    }

    public JwtAuthResponse(String accessToekn, String tokenType) {
        this.accessToekn = accessToekn;
        this.tokenType = tokenType;
    }

    public String getAccessToekn() {
        return accessToekn;
    }

    public void setAccessToekn(String accessToekn) {
        this.accessToekn = accessToekn;
    }

    public String getTokenType() {
        return tokenType;
    }

    public void setTokenType(String tokenType) {
        this.tokenType = tokenType;
    }
}
