package com.scaler.passwordgenerator.controller;

import com.scaler.passwordgenerator.dto.PasswordRequestDto;
import com.scaler.passwordgenerator.dto.PasswordResponseDto;
import com.scaler.passwordgenerator.service.PasswordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/password")
public class PasswordController {

    @Autowired
    private PasswordService passwordService;

    @PostMapping("/generate")
    public ResponseEntity<PasswordResponseDto> generatePassword(@RequestBody PasswordRequestDto passwordRequestDto) {
        String generatedPassword = passwordService.generatePassword(passwordRequestDto);
        PasswordResponseDto response = new PasswordResponseDto(
                generatedPassword,
                "Password generated successfully",
                true
        );
        return ResponseEntity.ok(response);
    }
}