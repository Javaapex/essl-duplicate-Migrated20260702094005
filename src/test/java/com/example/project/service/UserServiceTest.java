package com.example.project.service;

import com.example.project.model.User;
import com.example.project.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    @BeforeEach
    void setup() {
        userService = new UserService(userRepository);
    }

    @Test
    void testGetUsers() {
        List<User> users = new ArrayList<>();
        users.add(new User("test@example.com", "password", "John", "Doe", LocalDate.now(), "1234567890", "Test Address"));
        when(userRepository.findAll()).thenReturn(users);
        List<User> result = userService.getUsers();
        assertEquals(users, result);
    }

    @Test
    void testGetUsersEmpty() {
        when(userRepository.findAll()).thenReturn(new ArrayList<>());
        List<User> result = userService.getUsers();
        assertEquals(new ArrayList<>(), result);
    }

    @Test
    void testGetUser() {
        User user = new User("test@example.com", "password", "John", "Doe", LocalDate.now(), "1234567890", "Test Address");
        when(userRepository.findUserByEmail("test@example.com")).thenReturn(Optional.of(user));
        User result = userService.getUser("test@example.com", "password");
        assertEquals(user, result);
    }

    @Test
    void testGetUserWrongPassword() {
        User user = new User("test@example.com", "password", "John", "Doe", LocalDate.now(), "1234567890", "Test Address");
        when(userRepository.findUserByEmail("test@example.com")).thenReturn(Optional.of(user));
        assertThrows(IllegalStateException.class, () -> userService.getUser("test@example.com", "wrongpassword"));
    }

    @Test
    void testGetUserNotFound() {
        when(userRepository.findUserByEmail("test@example.com")).thenReturn(Optional.empty());
        assertThrows(IllegalStateException.class, () -> userService.getUser("test@example.com", "password"));
    }

    @Test
    void testGetUserByEmail() {
        User user = new User("test@example.com", "password", "John", "Doe", LocalDate.now(), "1234567890", "Test Address");
        when(userRepository.findUserByEmail("test@example.com")).thenReturn(Optional.of(user));
        User result = userService.getUserByEmail("test@example.com");
        assertEquals(user, result);
    }

    @Test
    void testGetUserByEmailNotFound() {
        when(userRepository.findUserByEmail("test@example.com")).thenReturn(Optional.empty());
        assertThrows(IllegalStateException.class, () -> userService.getUserByEmail("test@example.com"));
    }

    @Test
    void testAddNewUser() {
        User user = new User("test@example.com", "password", "John", "Doe", LocalDate.now(), "1234567890", "Test Address");
        when(userRepository.findUserByEmail("test@example.com")).thenReturn(Optional.empty());
        userService.addNewUser(user);
        verify(userRepository, times(1)).save(any(User.class));
    }

    @Test
    void testAddNewUserEmailTaken() {
        User user = new User("test@example.com", "password", "John", "Doe", LocalDate.now(), "1234567890", "Test Address");
        when(userRepository.findUserByEmail("test@example.com")).thenReturn(Optional.of(user));
        assertThrows(IllegalStateException.class, () -> userService.addNewUser(user));
    }

    @Test
    void testUpdateUser() {
        User existingUser = new User("test@example.com", "password", "John", "Doe", LocalDate.now(), "1234567890", "Test Address");
        User updatedUser = new User("test@example.com", "password", "Jane", "Doe", LocalDate.now(), "1234567890", "Test Address");
        when(userRepository.findUserByEmail("test@example.com")).thenReturn(Optional.of(existingUser));
        userService.updateUser("test@example.com", updatedUser);
        verify(userRepository, times(1)).save(any(User.class));
    }

    @Test
    void testUpdateUserNotFound() {
        User updatedUser = new User("test@example.com", "password", "Jane", "Doe", LocalDate.now(), "1234567890", "Test Address");
        when(userRepository.findUserByEmail("test@example.com")).thenReturn(Optional.empty());
        assertThrows(IllegalStateException.class, () -> userService.updateUser("test@example.com", updatedUser));
    }

    @Test
    void testDeleteUserByEmail() {
        User user = new User("test@example.com", "password", "John", "Doe", LocalDate.now(), "1234567890", "Test Address");
        when(userRepository.findUserByEmail("test@example.com")).thenReturn(Optional.of(user));
        userService.deleteUserByEmail("test@example.com");
        verify(userRepository, times(1)).deleteById(any());
    }

    @Test
    void testDeleteUserByEmailNotFound() {
        when(userRepository.findUserByEmail("test@example.com")).thenReturn(Optional.empty());
        assertThrows(IllegalStateException.class, () -> userService.deleteUserByEmail("test@example.com"));
    }
}