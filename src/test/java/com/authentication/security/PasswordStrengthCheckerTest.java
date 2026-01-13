package com.authentication.security;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Unit tests for PasswordStrengthChecker
 */
public class PasswordStrengthCheckerTest {

    @Test
    public void testVeryWeakPassword() {
        String password = "123";
        PasswordStrengthChecker.StrengthLevel level = PasswordStrengthChecker.checkStrength(password);
        assertTrue(level.getScore() <= PasswordStrengthChecker.StrengthLevel.WEAK.getScore());
    }

    @Test
    public void testWeakPassword() {
        String password = "password";
        PasswordStrengthChecker.StrengthLevel level = PasswordStrengthChecker.checkStrength(password);
        assertTrue(level.getScore() <= PasswordStrengthChecker.StrengthLevel.FAIR.getScore());
    }

    @Test
    public void testGoodPassword() {
        String password = "Password123!";
        PasswordStrengthChecker.StrengthLevel level = PasswordStrengthChecker.checkStrength(password);
        assertTrue(level.getScore() >= PasswordStrengthChecker.StrengthLevel.FAIR.getScore());
    }

    @Test
    public void testStrongPassword() {
        String password = "MyStr0ng!Password";
        PasswordStrengthChecker.StrengthLevel level = PasswordStrengthChecker.checkStrength(password);
        assertTrue(level.getScore() >= PasswordStrengthChecker.StrengthLevel.GOOD.getScore());
    }

    @Test
    public void testRequirements() {
        String weakPassword = "pass";
        String requirements = PasswordStrengthChecker.getRequirementsMessage(weakPassword);
        assertNotNull(requirements);
        assertTrue(requirements.length() > 0);
    }
}
