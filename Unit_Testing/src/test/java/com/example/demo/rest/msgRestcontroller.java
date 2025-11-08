package com.example.demo.rest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.mock.web.MockHttpServletResponse;

import com.example.demo.Controller.MsgRestController;
import com.example.demo.service.Msgservice;

@WebMvcTest(controllers = MsgRestController.class)
public class msgRestcontroller {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private Msgservice msgservice;

    @Test
    public void testGreetMsg() throws Exception {

        // Arrange: Mock the service call
        when(msgservice.getGreetMsg()).thenReturn("Dummy Text");

        // Act: Perform the HTTP GET request to the /greet endpoint
        MvcResult mvcResult = mockMvc.perform(get("/greet")).andReturn();
        MockHttpServletResponse response = mvcResult.getResponse();

        // Assert: Check if status is OK (200)
        int actualStatusCode = response.getStatus();
        int expectedStatusCode = 200;
        assertEquals(expectedStatusCode, actualStatusCode);
    }
}
