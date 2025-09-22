package com.scaler.passwordgenerator.service;

import com.scaler.passwordgenerator.dto.PasswordRequestDto;
import com.scaler.passwordgenerator.util.PasswordGenerator;
import org.springframework.stereotype.Service;

@Service
public class PasswordService {

    public String generatePassword(PasswordRequestDto requestDto) {
        // Validate input
        if (requestDto.getLength() < 4) {
            throw new IllegalArgumentException("Password length must be at least 4 characters");
        }

        return PasswordGenerator.generatePassword(
                requestDto.getLength(),
                requestDto.isIncludeUpperCase(),
                requestDto.isIncludeLowerCase(),
                requestDto.isIncludeNumbers(),
                requestDto.isIncludeSpecialChars()
        );
    }
}
