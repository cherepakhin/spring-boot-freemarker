package ru.perm.v.freemarker.db;

import org.junit.jupiter.api.Test;
import ru.perm.v.freemarker.entity.Employee;
import ru.perm.v.freemarker.entity.Team;

import static org.junit.jupiter.api.Assertions.*;

public class DataBaseTest {

	@Test
	public void testEmployeesListShouldNotBeNull() {
		assertNotNull(DataBase.employees);
	}

	@Test
	public void testEmployeesListShouldHaveThreeEmployees() {
		assertEquals(3, DataBase.employees.size());
	}

	@Test
	public void testEmployee1HasCorrectData() {
		Employee expected = DataBase.empl1;
		assertEquals(1L, expected.getN());
		assertEquals("Иван", expected.getName());
		assertEquals("Москва", expected.getLocation());
	}

	@Test
	public void testEmployee2HasCorrectData() {
		Employee expected = DataBase.empl2;
		assertEquals(2L, expected.getN());
		assertEquals("Василий", expected.getName());
		assertEquals("Пермь", expected.getLocation());
	}

	@Test
	public void testEmployee3HasCorrectData() {
		Employee expected = DataBase.empl3;
		assertEquals(3L, expected.getN());
		assertEquals("Employee 3", expected.getName());
		assertEquals("Location Employee 3", expected.getLocation());
	}

	@Test
	public void testTeamsListShouldNotBeNull() {
		assertNotNull(DataBase.teams);
	}

	@Test
	public void testTeamsListShouldHaveTwoTeams() {
		assertEquals(2, DataBase.teams.size());
	}

	@Test
	public void testTeam1HasCorrectData() {
		Team team = DataBase.team1;
		assertEquals(1L, team.getN());
		assertEquals("Team 1", team.getName());
		assertNotNull(team.getMembers());
		assertTrue(team.getMembers().contains(DataBase.empl1));
		assertTrue(team.getMembers().contains(DataBase.empl2));
		assertTrue(team.getMembers().contains(DataBase.empl3));
	}

	@Test
	public void testTeam2HasCorrectData() {
		Team team = DataBase.team2;
		assertEquals(2L, team.getN());
		assertEquals("Team 2", team.getName());
		assertNotNull(team.getMembers());
		assertEquals(1, team.getMembers().size());
		assertTrue(team.getMembers().contains(DataBase.empl3));
	}
}