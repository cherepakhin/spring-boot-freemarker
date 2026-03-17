package ru.perm.v.freemarker.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(TeamController.class)
public class TeamControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@Test
	public void getById() throws Exception {
		Long existingId = 1L; // Предполагается, что в ru.perm.v.freemarker.db.DataBase.teams есть команда с n = 1

		mockMvc.perform(get("/team/{n}", existingId))
				.andExpect(status().isOk())
				.andExpect(view().name("team/team"))
				.andExpect(model().attributeExists("team", "teamMembers"))
				.andExpect(model().attribute("team", org.hamcrest.Matchers.notNullValue()))
				.andExpect(model().attribute("teamMembers", org.hamcrest.Matchers.notNullValue()));
	}

	@Test
	public void getByNotExistId() throws Exception {
		Long nonExistingId = 999L;

		mockMvc.perform(get("/team/{n}", nonExistingId))
				.andExpect(status().isOk())
				.andExpect(view().name("team/team_not_found"))
				.andExpect(model().attributeExists("n"))
				.andExpect(model().attribute("n", nonExistingId)
				);
	}
}