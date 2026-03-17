package ru.perm.v.freemarker.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(EmployeeController.class)
public class EmployeeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    public void testWelcomeEndpoint() throws Exception {
        String name = "Иван";

        mockMvc.perform(get("/employees/{n}", 1))
                .andExpect(status().isOk())
                .andExpect(view().name("welcome"))
                .andExpect(model().attribute("name", name))
                .andExpect(model().attribute("location", "Пермь"));
    }

    @Test
    public void testFindTeamEndpoint() throws Exception {
        String name = "Иван";

        mockMvc.perform(get("/employees/{name}/team", name))
                .andExpect(status().isOk())
                .andExpect(view().name("team"))
                .andExpect(model().attribute("name", name))
                .andExpect(model().attribute("teamMembers", Arrays.asList("Света", "Аня", "Вова")));
    }
}