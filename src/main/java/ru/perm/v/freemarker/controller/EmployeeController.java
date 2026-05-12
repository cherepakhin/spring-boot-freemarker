package ru.perm.v.freemarker.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;
import ru.perm.v.freemarker.db.DataBase;
import ru.perm.v.freemarker.entity.Employee;

import java.util.List;
import java.util.Optional;
import java.util.logging.Logger;
import java.util.stream.Collectors;

import static java.lang.String.format;
import static ru.perm.v.freemarker.db.DataBase.employees;

@Controller
@RequestMapping("/employee")
public class EmployeeController {

	Logger logger = Logger.getLogger(this.getClass().getName());

	@GetMapping("/id/{n}")
	public ModelAndView welcome(@PathVariable Long n) {
		logger.info(format("Get Employee n = %s", n));
		ModelAndView mv = new ModelAndView();
		// Placeholders, later used in template file
		Optional<Employee> foundEmpl = employees.stream().filter(e -> e.getN().equals(n)).findFirst();
		if (foundEmpl.isPresent()) {
			Employee empl = foundEmpl.get();
			mv.addObject("name", empl.getName());
			mv.addObject("location", empl.getLocation());
			// Template file name
			mv.setViewName("empl/employee"); // resource/template/employee.ftlh
			return mv; // return ModelAndView, view = "welcome" , но можно и просто return "welcome";
		} else {
			mv.addObject("n", n);
			mv.setViewName("empl/employee_not_found");
			return mv;
		}
	}

	@GetMapping("/search")
	public ModelAndView search(
			@RequestParam(required = false) String n,
			@RequestParam(required = false) String name,
			@RequestParam(required = false) String location) {

		List<Employee> results = DataBase.employees.stream()
				.filter(e -> n == null || e.getN().equals(n))
				.filter(e -> name == null || e.getName().toLowerCase().contains(name.toLowerCase()))
				.filter(e -> location == null || e.getLocation().toLowerCase().contains(location.toLowerCase()))
				.collect(Collectors.toList());

		ModelAndView modelAndView = new ModelAndView("empl/search_results");
		modelAndView.addObject("results", results);
		modelAndView.addObject("query", String.format("n=%s, name=%s, location=%s", n, name, location));
		return modelAndView;
	}
}
