package org.websparrow.controller;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class EmployeeController {

	Employee empl1= new Employee(1L, "Иван", "Пермь");
	Employee empl2= new Employee(2L, "Василий", "Москва");
	Employee empl3= new Employee(3L, "Empl 3", "Paris");

	private List<Employee> employees = Arrays.asList(empl1, empl2);

	private Team team1 = new Team(1L, "Team 1", employees);
	private Team team2 = new Team(2L, "Team 2", List.of(empl3));

	private List<Team> teams = Arrays.asList(team1, team2);

	@GetMapping("/employees/{n}")
	public ModelAndView welcome(@PathVariable Long n) {
		ModelAndView mv = new ModelAndView();
		// Placeholders, later used in template file
		Optional<Employee> foundEmpl = employees.stream().filter(e -> e.getN().equals(n)).findFirst();
		if(foundEmpl.isPresent()) {
			Employee empl = foundEmpl.get();
			mv.addObject("name", empl.getName());
			mv.addObject("location", empl.getLocation());
			// Template file name
			mv.setViewName("welcome"); // resource/template/welcome.ftlh
			return mv; // return ModelAndView, view = "welcome" , но можно и просто return "welcome";
		} else {
			mv.addObject("n", n);
			mv.setViewName("welcome_not_found");
			return mv;
		}
	}

	@GetMapping("/employees/team/{n}")
	public ModelAndView findTeam(@PathVariable Long n) {
		ModelAndView mv = new ModelAndView();
		Optional<Team> found = teams.stream().filter(t -> t.getN().equals(n)).findFirst();
		if(found.isPresent()) {
			Team team = found.get();
			mv.addObject("team", team);
			mv.addObject("teamMembers", team.getMembers());
		}
		mv.setViewName("team"); // resource/template/team.ftlh
		return mv;
	}
}
