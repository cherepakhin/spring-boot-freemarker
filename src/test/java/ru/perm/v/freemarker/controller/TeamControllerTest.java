package ru.perm.v.freemarker.controller;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TeamControllerTest {

	@Test
	void getNextTeamN() {
		TeamController ctrl =  new TeamController();
		Long nextN = ctrl.getNextTeamN();

		assertEquals(3L, nextN); // see DataBase.java
	}

}
