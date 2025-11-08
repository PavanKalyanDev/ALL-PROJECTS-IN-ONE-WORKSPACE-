package com.example.demo.Controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.http.MediaType;

import com.example.demo.model.Employee;
import com.fasterxml.jackson.databind.ObjectMapper;

@WebMvcTest(GaravaController.class)
public class TestController {
    
    @Autowired
    private MockMvc musinadi;
    
    @Autowired
    private ObjectMapper oG;

    @Test
    void testSave() throws Exception {
        Employee shar = new Employee("pavan", 1);

        String json = oG.writeValueAsString(shar);

        musinadi.perform(post("/garava/eguvapalli")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isOk())
                .andExpect(content().string("saved successfully"));
    }
}
