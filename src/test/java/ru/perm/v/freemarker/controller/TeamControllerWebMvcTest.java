package ru.perm.v.freemarker.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(TeamController.class)
public class TeamControllerWebMvcTest {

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
	public void testFindTeam_NonExistingId_ShouldStillReturnTeamViewButWithEmptyModel() throws Exception {
		Long nonExistingId = 999L;

		mockMvc.perform(get("/team/{n}", nonExistingId))
				.andExpect(status().isOk())
				.andExpect(view().name("team/team_not_found"))
				.andExpect(model().attributeDoesNotExist("team"))
				.andExpect(model().attributeDoesNotExist("teamMembers"));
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

	@Test
	public void testFindTeam_ExistingId_ShouldRenderTeamTemplateWithCorrectContent() throws Exception {
		Long existingTeamId = 2L; // Должна существовать team id=1 в DataBase.teams

		mockMvc.perform(get("/team/{n}", existingTeamId))
				.andExpect(status().isOk())
				.andExpect(view().name("team/team"))
				.andExpect(model().attributeExists("team", "teamMembers"))
				.andExpect(content().string(org.hamcrest.Matchers.containsString("Team: n=2, name=Team 2")))
				.andExpect(content().string(org.hamcrest.Matchers.containsString("<li>Employee 3</li>")))
				.andExpect(content().string(org.hamcrest.Matchers.containsString("<a href=\"/teams/employee/id/3\">Employee 3</a>")))
				.andExpect(content().string(org.hamcrest.Matchers.containsString("Go Back")));
	}

	@Test
	public void testFindTeam_NonExistingId_ShouldReturnTeamViewWithoutModel() throws Exception {
		Long nonExistingId = 999L;

		mockMvc.perform(get("/team/{n}", nonExistingId))
				.andExpect(status().isOk())
				.andExpect(view().name("team/team_not_found"))
				.andExpect(model().attributeDoesNotExist("team"))
				.andExpect(model().attributeDoesNotExist("teamMembers"))
				.andExpect(content().string(org.hamcrest.Matchers.not(org.hamcrest.Matchers.containsString("Not found Team with n=11"))))
				.andExpect(content().string(org.hamcrest.Matchers.containsString("Go Back")));
	}

}