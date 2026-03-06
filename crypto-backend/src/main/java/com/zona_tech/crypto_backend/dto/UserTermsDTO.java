package com.zona_tech.crypto_backend.dto;

public class UserTermsDTO {

    private boolean accepted;


    public UserTermsDTO() {
    }

    public UserTermsDTO(boolean accepted) {
        this.accepted = accepted;
    }


    public boolean isAccepted() {
        return accepted;
    }


    public void setAccepted(boolean accepted) {
        this.accepted = accepted;
    }
}