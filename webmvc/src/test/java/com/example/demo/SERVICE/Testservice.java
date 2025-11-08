package com.example.demo.SERVICE;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import com.example.demo.Repository.UserRepository;
import com.example.demo.entity.User;
import com.example.demo.service.Msgservice;

@SpringBootTest
public class Testservice {
    @InjectMocks
    private Msgservice msgf;

    @MockBean
    private UserRepository usertepo;

    @Test
    public void testGetUserByName() {
        User mockUser = new User(1L, "John Doe", "HR");
        when(usertepo.findByName("John Doe")).thenReturn(mockUser);

        User result = msgf.getUserByName("John Doe");

        assertEquals("John Doe", result.getName());
    }
}
