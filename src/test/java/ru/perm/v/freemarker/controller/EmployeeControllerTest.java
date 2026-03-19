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
        mockMvc.perform(get("/employee/{n}", 1))
                .andExpect(status().isOk())
                .andExpect(view().name("empl/employee"))
                .andExpect(model().attribute("name", "Иван"))
                .andExpect(model().attribute("location", "Москва"));
    }

	@Test
	public void getByNotExistId() throws Exception {
		Long nonExistingId = 999L;

		mockMvc.perform(get("/employee/{n}", nonExistingId))
				.andExpect(status().isOk())
				.andExpect(view().name("empl/employee_not_found"))
				.andExpect(model().attributeExists("n"))
				.andExpect(model().attribute("n", nonExistingId)
				);
	}

}