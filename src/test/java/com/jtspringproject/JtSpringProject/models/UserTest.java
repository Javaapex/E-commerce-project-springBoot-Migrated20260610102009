package com.jtspringproject.JtSpringProject.models;

.jtspringproject.JtSpringProject.models;

import com.jtspringproject.JtSpringProject.services.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class UserTest {

    @Mock
    private UserService userService;

    @InjectMocks
    private User user;

    @BeforeEach
    public void setup() {
        user = new User();
    }

    @Test
    public void testGetId() {
        // Test normal case
        user.setId(1);
        assertEquals(1, user.getId());

        // Test null case
        user.setId(null);
        assertThrows(NullPointerException.class, user::getId);
    }

    @Test
    public void testSetUsername() {
        // Test normal case
        user.setUsername("testUser");
        assertEquals("testUser", user.getUsername());

        // Test null case
        user.setUsername(null);
        assertThrows(NullPointerException.class, user::getUsername);
    }

    @Test
    public void testGetEmail() {
        // Test normal case
        user.setEmail("testEmail");
        assertEquals("testEmail", user.getEmail());

        // Test null case
        user.setEmail(null);
        assertThrows(NullPointerException.class, user::getEmail);
    }

    @Test
    public void testGetPassword() {
        // Test normal case
        user.setPassword("testPassword");
        assertEquals("testPassword", user.getPassword());

        // Test null case
        user.setPassword(null);
        assertThrows(NullPointerException.class, user::getPassword);
    }

    @Test
    public void testGetRole() {
        // Test normal case
        user.setRole("testRole");
        assertEquals("testRole", user.getRole());

        // Test null case
        user.setRole(null);
        assertThrows(NullPointerException.class, user::getRole);
    }

    @Test
    public void testGetAddress() {
        // Test normal case
        user.setAddress("testAddress");
        assertEquals("testAddress", user.getAddress());

        // Test null case
        user.setAddress(null);
        assertThrows(NullPointerException.class, user::getAddress);
    }
}