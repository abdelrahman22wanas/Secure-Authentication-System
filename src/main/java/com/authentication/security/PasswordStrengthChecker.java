package com.authentication.security;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Password strength checker utility
 */
public class PasswordStrengthChecker {
    private static final Logger logger = LoggerFactory.getLogger(PasswordStrengthChecker.class);

    /**
     * Strength levels
     */
    public enum StrengthLevel {
        VERY_WEAK("Very Weak", 0),
        WEAK("Weak", 1),
        FAIR("Fair", 2),
        GOOD("Good", 3),
        STRONG("Strong", 4),
        VERY_STRONG("Very Strong", 5);

        private final String label;
        private final int score;

        StrengthLevel(String label, int score) {
            this.label = label;
            this.score = score;
        }

        public String getLabel() {
            return label;
        }

        public int getScore() {
            return score;
        }
    }

    private static final int MIN_LENGTH = 8;
    private static final int GOOD_LENGTH = 12;
    private static final int STRONG_LENGTH = 16;

    /**
     * Checks the strength of a password
     * 
     * @param password the password to check
     * @return StrengthLevel indicating the password strength
     */
    public static StrengthLevel checkStrength(String password) {
        if (password == null || password.isEmpty()) {
            return StrengthLevel.VERY_WEAK;
        }

        int score = 0;

        // Length checks
        score += checkLength(password);

        // Character type checks
        score += checkCharacterTypes(password);

        // Pattern checks
        score += checkPatterns(password);

        StrengthLevel level = scoreToLevel(score);
        logger.debug("Password strength calculated: {} (score: {})", level.getLabel(), score);
        return level;
    }

    /**
     * Gets a detailed message about password requirements
     */
    public static String getRequirementsMessage(String password) {
        StringBuilder message = new StringBuilder();
        
        if (password == null || password.isEmpty()) {
            return "Password is empty";
        }

        if (password.length() < MIN_LENGTH) {
            message.append("• Password must be at least ").append(MIN_LENGTH).append(" characters\n");
        }
        if (!password.matches(".*[a-z].*")) {
            message.append("• Add lowercase letters (a-z)\n");
        }
        if (!password.matches(".*[A-Z].*")) {
            message.append("• Add uppercase letters (A-Z)\n");
        }
        if (!password.matches(".*[0-9].*")) {
            message.append("• Add numbers (0-9)\n");
        }
        if (!password.matches(".*[!@#$%^&*()_+\\-=\\[\\]{};':\"\\\\|,.<>/?].*")) {
            message.append("• Add special characters (!@#$%^&*...)\n");
        }

        if (message.length() == 0) {
            return "Password meets all requirements";
        }

        return message.toString().trim();
    }

    /**
     * Checks for common patterns and weak passwords
     */
    private static int checkPatterns(String password) {
        int score = 0;

        // Check for sequential characters
        if (!hasSequentialCharacters(password)) {
            score += 2;
        }

        // Check for repeated characters
        if (!hasExcessiveRepeatedCharacters(password)) {
            score += 2;
        }

        // Check for common words
        if (!containsCommonWords(password)) {
            score += 1;
        }

        return score;
    }

    /**
     * Checks character type diversity
     */
    private static int checkCharacterTypes(String password) {
        int score = 0;

        if (password.matches(".*[a-z].*")) score++;
        if (password.matches(".*[A-Z].*")) score++;
        if (password.matches(".*[0-9].*")) score++;
        if (password.matches(".*[!@#$%^&*()_+\\-=\\[\\]{};':\"\\\\|,.<>/?].*")) score += 2;

        return score;
    }

    /**
     * Checks password length
     */
    private static int checkLength(String password) {
        int score = 0;

        if (password.length() >= MIN_LENGTH) score++;
        if (password.length() >= GOOD_LENGTH) score++;
        if (password.length() >= STRONG_LENGTH) score++;

        return score;
    }

    /**
     * Detects sequential characters
     */
    private static boolean hasSequentialCharacters(String password) {
        for (int i = 0; i < password.length() - 2; i++) {
            char c1 = password.charAt(i);
            char c2 = password.charAt(i + 1);
            char c3 = password.charAt(i + 2);

            if (c2 == c1 + 1 && c3 == c2 + 1) {
                return true;
            }
        }
        return false;
    }

    /**
     * Detects excessive repeated characters
     */
    private static boolean hasExcessiveRepeatedCharacters(String password) {
        for (int i = 0; i < password.length() - 2; i++) {
            if (password.charAt(i) == password.charAt(i + 1) 
                && password.charAt(i + 1) == password.charAt(i + 2)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Checks for common words
     */
    private static boolean containsCommonWords(String password) {
        String[] commonWords = {"password", "123456", "qwerty", "admin", "letmein", 
                               "welcome", "monkey", "dragon", "master", "sunshine"};
        String lowerPassword = password.toLowerCase();

        for (String word : commonWords) {
            if (lowerPassword.contains(word)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Converts score to strength level
     */
    private static StrengthLevel scoreToLevel(int score) {
        if (score <= 2) return StrengthLevel.VERY_WEAK;
        if (score <= 4) return StrengthLevel.WEAK;
        if (score <= 6) return StrengthLevel.FAIR;
        if (score <= 8) return StrengthLevel.GOOD;
        if (score <= 10) return StrengthLevel.STRONG;
        return StrengthLevel.VERY_STRONG;
    }
}
