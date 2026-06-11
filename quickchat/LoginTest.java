package quickchat;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the Login class.
 * Tests cover username validation, password complexity, cell phone number format,
 * and login authentication as required by Part 1 of the PoE.
 */
public class LoginTest {

    private Login login;

    @BeforeEach
    public void setUp() {
        login = new Login("John", "Doe", "kyl_1", "Ch&&sec@ke99!", "+27838968976");
    }

    // ===== Username Tests =====

    @Test
    public void testUsernameCorrectlyFormatted() {
        login.setUsername("kyl_1");
        assertEquals(true, login.checkUserName());
    }

    @Test
    public void testUsernameIncorrectlyFormatted() {
        login.setUsername("kyle!!!!!!!");
        assertEquals(false, login.checkUserName());
    }

    @Test
    public void testUsernameHasUnderscoreButTooLong() {
        login.setUsername("kyle_toolong");
        assertFalse(login.checkUserName());
    }

    @Test
    public void testUsernameNoUnderscore() {
        login.setUsername("kyle1");
        assertFalse(login.checkUserName());
    }

    @Test
    public void testUsernameCorrectlyFormattedReturnsTrue() {
        login.setUsername("kyl_1");
        assertTrue(login.checkUserName());
    }

    @Test
    public void testUsernameIncorrectlyFormattedReturnsFalse() {
        login.setUsername("kyle!!!!!!!");
        assertFalse(login.checkUserName());
    }

    // ===== Password Tests =====

    @Test
    public void testPasswordMeetsComplexityRequirements() {
        login.setPassword("Ch&&sec@ke99!");
        login.setUsername("kyl_1");
        login.setCellPhoneNumber("+27838968976");
        assertEquals("Registration successful! Username successfully captured. Password successfully captured. Cell phone number successfully added.", login.registerUser());
    }

    @Test
    public void testPasswordDoesNotMeetComplexityRequirements() {
        login.setPassword("password");
        login.setUsername("kyl_1");
        assertEquals("Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.", login.registerUser());
    }

    @Test
    public void testPasswordMeetsComplexityReturnsTrue() {
        login.setPassword("Ch&&sec@ke99!");
        assertTrue(login.checkPasswordComplexity());
    }

    @Test
    public void testPasswordDoesNotMeetComplexityReturnsFalse() {
        login.setPassword("password");
        assertFalse(login.checkPasswordComplexity());
    }

    @Test
    public void testPasswordTooShort() {
        login.setPassword("Ab1!");
        assertFalse(login.checkPasswordComplexity());
    }

    @Test
    public void testPasswordNoCapital() {
        login.setPassword("abcdef1!");
        assertFalse(login.checkPasswordComplexity());
    }

    @Test
    public void testPasswordNoNumber() {
        login.setPassword("Abcdefg!");
        assertFalse(login.checkPasswordComplexity());
    }

    @Test
    public void testPasswordNoSpecialChar() {
        login.setPassword("Abcdefg1");
        assertFalse(login.checkPasswordComplexity());
    }

    // ===== Cell Phone Tests =====

    @Test
    public void testCellPhoneCorrectlyFormatted() {
        login.setUsername("kyl_1");
        login.setPassword("Ch&&sec@ke99!");
        login.setCellPhoneNumber("+27838968976");
        assertEquals("Registration successful! Username successfully captured. Password successfully captured. Cell phone number successfully added.", login.registerUser());
    }

    @Test
    public void testCellPhoneIncorrectlyFormatted() {
        login.setUsername("kyl_1");
        login.setPassword("Ch&&sec@ke99!");
        login.setCellPhoneNumber("08966553");
        assertEquals("Cell phone number incorrectly formatted or does not contain international code.", login.registerUser());
    }

    @Test
    public void testCellPhoneCorrectlyFormattedReturnsTrue() {
        login.setCellPhoneNumber("+27838968976");
        assertTrue(login.checkCellPhoneNumber());
    }

    @Test
    public void testCellPhoneIncorrectlyFormattedReturnsFalse() {
        login.setCellPhoneNumber("08966553");
        assertFalse(login.checkCellPhoneNumber());
    }

    @Test
    public void testCellPhoneNoPlusSign() {
        login.setCellPhoneNumber("27838968976");
        assertFalse(login.checkCellPhoneNumber());
    }

    // ===== Username Registration Message Tests =====

    @Test
    public void testUsernameCorrectlyFormattedRegistrationMessage() {
        login.setUsername("kyl_1");
        login.setPassword("Ch&&sec@ke99!");
        login.setCellPhoneNumber("+27838968976");
        String result = login.registerUser();
        assertTrue(result.contains("Registration successful"));
    }

    @Test
    public void testUsernameIncorrectlyFormattedRegistrationMessage() {
        login.setUsername("kyle!!!!!!!");
        assertEquals("Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters in length.", login.registerUser());
    }

    // ===== Login Tests =====

    @Test
    public void testLoginSuccessful() {
        assertTrue(login.loginUser("kyl_1", "Ch&&sec@ke99!"));
    }

    @Test
    public void testLoginFailed() {
        assertFalse(login.loginUser("wronguser", "wrongpass"));
    }

    @Test
    public void testLoginSuccessfulMessage() {
        String result = login.returnLoginStatus("kyl_1", "Ch&&sec@ke99!");
        assertEquals("Welcome John, Doe it is great to see you again.", result);
    }

    @Test
    public void testLoginFailedMessage() {
        String result = login.returnLoginStatus("wronguser", "wrongpass");
        assertEquals("Username or password incorrect, please try again.", result);
    }

    @Test
    public void testLoginWrongPassword() {
        assertFalse(login.loginUser("kyl_1", "WrongPassword"));
    }

    @Test
    public void testLoginWrongUsername() {
        assertFalse(login.loginUser("wrong", "Ch&&sec@ke99!"));
    }
}
