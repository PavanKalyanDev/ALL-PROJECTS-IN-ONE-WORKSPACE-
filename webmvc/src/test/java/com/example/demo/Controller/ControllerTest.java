package com.example.demo.Controller;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import com.example.demo.service.Msgservice;

@WebMvcTest(controllers = MsgController.class)
public class ControllerTest {

    @Autowired
    private MockMvc mvc;

    @MockBean  // Very important: use @MockBean to create mock of Msgservice
    private Msgservice msgservice;

    @Test
    void testGetWelcomeMsg() throws Exception {
        String expectedMsg = "welcome to pavan kalyan";
        when(msgservice.getWelcomeMsg()).thenReturn(expectedMsg);

        String actualResponse = mvc.perform(get("/api/welcome"))
                .andExpect(status().isOk())
                .andReturn()
                .getResponse()
                .getContentAsString();

        assertEquals(expectedMsg, actualResponse);
    }

	/*
	 * @Test void testGetgetGreetMsg() throws Exception { String expectedMsg =
	 * "good pavan"; when(msgservice.getGreetMsg()).thenReturn(expectedMsg);
	 * 
	 * String actualResponse = mvc.perform(get("/api/greet"))
	 * .andExpect(status().isOk()) .andReturn() .getResponse()
	 * .getContentAsString();
	 * 
	 * assertEquals(expectedMsg, actualResponse); }
	 */
    @Test
    void testGetGreetMsg_ShouldFail() throws Exception {
        when(msgservice.getGreetMsg()).thenReturn("good morning");

        String actualResponse = mvc.perform(get("/api/greet"))
                .andExpect(status().isOk())
                .andReturn()
                .getResponse()
                .getContentAsString();

        assertEquals("good morning", actualResponse);  // ❌ This will fail
    }
}
