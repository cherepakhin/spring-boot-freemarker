package ru.perm.v.freemarker.db;

import ru.perm.v.freemarker.entity.Employee;
import ru.perm.v.freemarker.entity.Team;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class DataBase {
	public static Employee empl1= new Employee(1L, "Иван", "Москва");
	public static Employee empl2= new Employee(2L, "Василий", "Пермь");
	public static Employee empl3= new Employee(3L, "Employee 3", "Location Employee 3");

	public static List<Employee> employees = Arrays.asList(empl1, empl2, empl3);

	public static Team team1 = new Team(1L, "Team 1", employees);
	public static Team team2 = new Team(2L, "Team 2", List.of(empl3));

	public static ArrayList<Team> teams = new ArrayList<>(Arrays.asList(team1, team2));
}
