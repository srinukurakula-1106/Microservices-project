package com.example.userservice;

import com.example.userservice.model.User;
import com.example.userservice.repository.UserRepository;
import com.example.userservice.service.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class UserServiceTest {

    @Autowired
    private UserService userService;

    @Autowired
    private UserRepository userRepository;

    @Test
    void shouldCreateAndFetchUsers() {
        User user = new User("John Doe", "john@example.com");

        userService.create(user);

        List<User> users = userService.getAll();

        assertEquals(1, users.size());
        assertEquals("John Doe", users.get(0).getName());
        assertEquals("john@example.com", users.get(0).getEmail());
    }

    @Test
    void shouldGetUserById() {
        User user = new User("Jane", "jane@example.com");
        User saved = userService.create(user);

        User found = userService.get(saved.getId());

        assertNotNull(found);
        assertEquals("Jane", found.getName());
    }

    @Test
    void shouldReturnNullWhenUserNotFound() {
        User user = userService.get(999L);

        assertNull(user);
    }
}
