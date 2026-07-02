package com.example.project.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class UserTest {

    private User user;

    @BeforeEach
    public void setup() {
        user = new User();
    }

    @Test
    public void testGetAgeNullDob() {
        user.setDob(null);
        assertNull(user.getAge());
    }

    @Test
    public void testGetAgeValidDob() {
        LocalDate dob = LocalDate.now().minusYears(30);
        user.setDob(dob);
        long age = ChronoUnit.YEARS.between(dob, LocalDate.now());
        assertEquals((int) age, user.getAge());
    }

    @Test
    public void testGetAgeEdgeCaseDob() {
        LocalDate dob = LocalDate.now();
        user.setDob(dob);
        assertEquals(0, user.getAge());
    }

    @Test
    public void testGetAgeFutureDob() {
        LocalDate dob = LocalDate.now().plusYears(1);
        user.setDob(dob);
        assertEquals(-1, user.getAge());
    }

    @Test
    public void testSetId() {
        Long id = 1L;
        user.setId(id);
        assertEquals(id, user.getId());
    }

    @Test
    public void testSetFirstname() {
        String firstname = "John";
        user.setFirstname(firstname);
        assertEquals(firstname, user.getFirstname());
    }

    @Test
    public void testSetLastname() {
        String lastname = "Doe";
        user.setLastname(lastname);
        assertEquals(lastname, user.getLastname());
    }

    @Test
    public void testSetEmail() {
        String email = "john.doe@example.com";
        user.setEmail(email);
        assertEquals(email, user.getEmail());
    }

    @Test
    public void testSetPassword() {
        String password = "password123";
        user.setPassword(password);
        assertEquals(password, user.getPassword());
    }

    @Test
    public void testSetPhone() {
        String phone = "1234567890";
        user.setPhone(phone);
        assertEquals(phone, user.getPhone());
    }

    @Test
    public void testSetAddress() {
        String address = "123 Main St";
        user.setAddress(address);
        assertEquals(address, user.getAddress());
    }

    @Test
    public void testToString() {
        User user = new User(1L, "John", "Doe", "john.doe@example.com", LocalDate.now(), "password123", "1234567890", "123 Main St");
        String toString = user.toString();
        assertEquals("User(id=1, firstname=John, lastname=Doe, email=john.doe@example.com, dob=" + LocalDate.now() + ", password=password123, phone=1234567890, address=123 Main St)", toString);
    }

    @Test
    public void testEquals() {
        User user1 = new User(1L, "John", "Doe", "john.doe@example.com", LocalDate.now(), "password123", "1234567890", "123 Main St");
        User user2 = new User(1L, "John", "Doe", "john.doe@example.com", LocalDate.now(), "password123", "1234567890", "123 Main St");
        assertEquals(user1, user2);
    }

    @Test
    public void testHashCode() {
        User user1 = new User(1L, "John", "Doe", "john.doe@example.com", LocalDate.now(), "password123", "1234567890", "123 Main St");
        User user2 = new User(1L, "John", "Doe", "john.doe@example.com", LocalDate.now(), "password123", "1234567890", "123 Main St");
        assertEquals(user1.hashCode(), user2.hashCode());
    }
}