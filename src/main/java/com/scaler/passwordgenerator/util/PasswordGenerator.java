package com.scaler.passwordgenerator.util;

public class PasswordGenerator {
    private static final String LOWERCASE_CHARS = "abcdefghijklmnopqrstuvwxyz";
    private static final String UPPERCASE_CHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String NUMBERS = "0123456789";
    private static final String SPECIAL_CHARS = "!@#$%^&*()_+-=[]{}|;:,.<>?";

    public static String generatePassword(int length, boolean includeUpperCase,
                                          boolean includeLowerCase, boolean includeNumbers,
                                          boolean includeSpecialChars) {
        StringBuilder characters = new StringBuilder();
        StringBuilder password = new StringBuilder();

        if (includeLowerCase) characters.append(LOWERCASE_CHARS);
        if (includeUpperCase) characters.append(UPPERCASE_CHARS);
        if (includeNumbers) characters.append(NUMBERS);
        if (includeSpecialChars) characters.append(SPECIAL_CHARS);

        if (characters.length() == 0) {
            throw new IllegalArgumentException("At least one character set must be selected");
        }

        for (int i = 0; i < length; i++) {
            int randomIndex = (int) (Math.random() * characters.length());
            password.append(characters.charAt(randomIndex));
        }

        return password.toString();
    }
}
