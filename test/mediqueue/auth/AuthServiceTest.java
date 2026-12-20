package mediqueue.auth;

import mediqueue.auth.AuthService.Role;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * JUnit 4 tests for AuthService.
 */
public class AuthServiceTest {

    @Test
    public void testAlphabetOnly() {
        assertTrue(AuthService.isAlphabetOnly("Ali Khan"));
        assertFalse(AuthService.isAlphabetOnly("Ali123"));
        assertFalse(AuthService.isAlphabetOnly(""));
    }

    @Test
    public void testNumericOnly() {
        assertTrue(AuthService.isNumericOnly("03001234567"));
        assertFalse(AuthService.isNumericOnly("0300abc"));
        assertFalse(AuthService.isNumericOnly(" "));
    }

    @Test
    public void testAlphanumericAndPassword() {
        assertTrue(AuthService.isAlphanumeric("user_123"));
        assertFalse(AuthService.isAlphanumeric("user@123"));
        assertTrue(AuthService.containsBothLettersAndNumbers("abc123"));
        assertFalse(AuthService.containsBothLettersAndNumbers("abcdef"));
        assertFalse(AuthService.containsBothLettersAndNumbers("123456"));
    }

    @Test
    public void testRoleFromString() {
        assertEquals(Role.DOCTOR, Role.fromString("doctor"));
        assertEquals(Role.PATIENT, Role.fromString("PATIENT"));
        assertNull(Role.fromString("unknown"));
    }

    @Test
    public void testInvalidLoginAndRegister() {
        AuthService auth = new AuthService();
        assertNull(auth.login("", "pass12".toCharArray(), Role.PATIENT));
        assertFalse(auth.register("123", "usr", "abc123".toCharArray(), Role.PATIENT));
    }
}
