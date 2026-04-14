package com.mycompany.chatpoe;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class RegistrationTest {

    Registration reg = new Registration();
    Login login = new Login("ta_la", "Talha13*", "Talha", "Ganchi");

    // assertEquals tests
    @Test
    public void testUsernameCorrectlyFormatted() {
        assertEquals("Cell number successfully captured.",
            reg.registerUser("ta_la", "Talha13*", "+27831234567"));
    }

    @Test
    public void testUsernameIncorrectlyFormatted() {
        assertEquals("Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters in length.",
            reg.registerUser("talha123", "Talha13*", "+27831234567"));
    }

    @Test
    public void testPasswordDoesNotMeetComplexity() {
        assertEquals("Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.",
            reg.registerUser("ta_la", "password", "+27831234567"));
    }

    @Test
    public void testCellPhoneCorrectlyFormatted() {
        assertEquals("Cell number successfully captured.",
            reg.registerUser("ta_la", "Talha13*", "+27831234567"));
    }

    @Test
    public void testCellPhoneIncorrectlyFormatted() {
        assertEquals("Cell number is incorrectly formatted or does not contain an international code; please correct the number and try again.",
            reg.registerUser("ta_la", "Talha13*", "0831234567"));
    }

    // assertTrue/assertFalse tests
    @Test
    public void testLoginSuccessful() {
        assertTrue(login.loginUser("ta_la", "Talha13*"));
    }

    @Test
    public void testLoginFailed() {
        assertFalse(login.loginUser("wronguser", "wrongpass"));
    }

    @Test
    public void testUsernameCorrectlyFormattedBool() {
        assertTrue(reg.checkUserName("ta_la"));
    }

    @Test
    public void testUsernameIncorrectlyFormattedBool() {
        assertFalse(reg.checkUserName("talha123"));
    }

    @Test
    public void testPasswordMeetsComplexity() {
        assertTrue(reg.checkPasswordComplexity("Talha13*"));
    }

    @Test
    public void testPasswordDoesNotMeetComplexityBool() {
        assertFalse(reg.checkPasswordComplexity("password"));
    }

    @Test
    public void testCellPhoneCorrectlyFormattedBool() {
        assertTrue(reg.checkCellPhoneNumber("+27831234567"));
    }

    @Test
    public void testCellPhoneIncorrectlyFormattedBool() {
        assertFalse(reg.checkCellPhoneNumber("0831234567"));
    }
}