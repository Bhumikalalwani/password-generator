package com.scaler.passwordgenerator.dto;

public class PasswordRequestDto {
    private int length;
    private boolean includeUpperCase;
    private boolean includeLowerCase;
    private boolean includeNumbers;
    private boolean includeSpecialChars;

    // Default constructor
    public PasswordRequestDto() {
    }

    // Getters and Setters
    public int getLength() {
        return length;
    }

    public void setLength(int length) {
        this.length = length;
    }

    public boolean isIncludeUpperCase() {
        return includeUpperCase;
    }

    public void setIncludeUpperCase(boolean includeUpperCase) {
        this.includeUpperCase = includeUpperCase;
    }

    public boolean isIncludeLowerCase() {
        return includeLowerCase;
    }

    public void setIncludeLowerCase(boolean includeLowerCase) {
        this.includeLowerCase = includeLowerCase;
    }

    public boolean isIncludeNumbers() {
        return includeNumbers;
    }

    public void setIncludeNumbers(boolean includeNumbers) {
        this.includeNumbers = includeNumbers;
    }

    public boolean isIncludeSpecialChars() {
        return includeSpecialChars;
    }

    public void setIncludeSpecialChars(boolean includeSpecialChars) {
        this.includeSpecialChars = includeSpecialChars;
    }
}