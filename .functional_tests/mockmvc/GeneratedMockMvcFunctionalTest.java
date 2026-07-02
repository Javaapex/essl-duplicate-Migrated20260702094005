import com.example.project.model.User;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import java.time.LocalDate;
import java.util.Random;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class GeneratedSeleniumFunctionalTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    private String email;
    private User user;

    @BeforeEach
    void setUp() {
        email = "functional_test_" + System.currentTimeMillis() + "@example.com";
        user = new User(
                "John",
                "Doe",
                email,
                LocalDate.of(1990, 1, 1),
                "password123",
                "1234567890",
                "123 Main St"
        );
    }

    @AfterEach
    void tearDown() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.delete("/api/v1/user/delete")
                .param("email", email));
    }

    @Test
    void testGetAllUsers() throws Exception {
        // Register a new user
        mockMvc.perform(MockMvcRequestBuilders.post("/api/v1/user/add")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(user)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("User registered successfully"));

        // Get all users
        mockMvc.perform(MockMvcRequestBuilders.get("/api/v1/user/all"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isNotEmpty());
    }

    @Test
    void testGetUser() throws Exception {
        // Register a new user
        mockMvc.perform(MockMvcRequestBuilders.post("/api/v1/user/add")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(user)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("User registered successfully"));

        // Get user by email and password
        mockMvc.perform(MockMvcRequestBuilders.get("/api/v1/user/get")
                .param("email", email)
                .param("password", "password123"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.email").value(email));
    }

    @Test
    void testGetUserInvalidPassword() throws Exception {
        // Register a new user
        mockMvc.perform(MockMvcRequestBuilders.post("/api/v1/user/add")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(user)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("User registered successfully"));

        // Get user by email and invalid password
        mockMvc.perform(MockMvcRequestBuilders.get("/api/v1/user/get")
                .param("email", email)
                .param("password", "wrongpassword"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void testGetUserInvalidEmail() throws Exception {
        // Register a new user
        mockMvc.perform(MockMvcRequestBuilders.post("/api/v1/user/add")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(user)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("User registered successfully"));

        // Get user by invalid email and password
        mockMvc.perform(MockMvcRequestBuilders.get("/api/v1/user/get")
                .param("email", "wrongemail@example.com")
                .param("password", "password123"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void testGetProfile() throws Exception {
        // Register a new user
        mockMvc.perform(MockMvcRequestBuilders.post("/api/v1/user/add")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(user)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("User registered successfully"));

        // Get user profile by email
        mockMvc.perform(MockMvcRequestBuilders.get("/api/v1/user/profile")
                .param("email", email))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.email").value(email));
    }

    @Test
    void testGetProfileInvalidEmail() throws Exception {
        // Register a new user
        mockMvc.perform(MockMvcRequestBuilders.post("/api/v1/user/add")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(user)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("User registered successfully"));

        // Get user profile by invalid email
        mockMvc.perform(MockMvcRequestBuilders.get("/api/v1/user/profile")
                .param("email", "wrongemail@example.com"))
                .andExpect(status().isNotFound());
    }

    @Test
    void testAddUser() throws Exception {
        // Register a new user
        mockMvc.perform(MockMvcRequestBuilders.post("/api/v1/user/add")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(user)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("User registered successfully"));
    }

    @Test
    void testAddUserInvalidEmail() throws Exception {
        // Register a new user with invalid email
        User invalidUser = new User(
                "John",
                "Doe",
                "invalidemail",
                LocalDate.of(1990, 1, 1),
                "password123",
                "1234567890",
                "123 Main St"
        );
        mockMvc.perform(MockMvcRequestBuilders.post("/api/v1/user/add")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(invalidUser)))
                .andExpect(status().isConflict());
    }

    @Test
    void testAddUserExistingEmail() throws Exception {
        // Register a new user
        mockMvc.perform(MockMvcRequestBuilders.post("/api/v1/user/add")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(user)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("User registered successfully"));

        // Register the same user again
        mockMvc.perform(MockMvcRequestBuilders.post("/api/v1/user/add")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(user)))
                .andExpect(status().isConflict());
    }

    @Test
    void testUpdateUser() throws Exception {
        // Register a new user
        mockMvc.perform(MockMvcRequestBuilders.post("/api/v1/user/add")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(user)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("User registered successfully"));

        // Update the user
        User updatedUser = new User(
                "Jane",
                "Doe",
                email,
                LocalDate.of(1990, 1, 1),
                "password123",
                "1234567890",
                "123 Main St"
        );
        mockMvc.perform(MockMvcRequestBuilders.put