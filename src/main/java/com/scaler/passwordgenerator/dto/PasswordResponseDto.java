package com.scaler.passwordgenerator.dto;

public class PasswordResponseDto {
    private String password;
    private String message;
    private boolean success;

    // Default constructor
    public PasswordResponseDto() {
    }

    // All args constructor
    public PasswordResponseDto(String password, String message, boolean success) {
        this.password = password;
        this.message = message;
        this.success = success;
    }

    // Getters and Setters
    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }
}