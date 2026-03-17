package ru.perm.v.freemarker.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;
import ru.perm.v.freemarker.entity.Employee;

import java.util.Optional;

import static ru.perm.v.freemarker.db.DataBase.employees;

@Controller
@RequestMapping("/employee")
public class EmployeeController {

	@GetMapping("/{n}")
	public ModelAndView welcome(@PathVariable Long n) {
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
}
