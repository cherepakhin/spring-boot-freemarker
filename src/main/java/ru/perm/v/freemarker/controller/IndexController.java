package ru.perm.v.freemarker.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

//TODO: delete static
import static ru.perm.v.freemarker.db.DataBase.teams;

@Controller
public class IndexController {
	@GetMapping("/")
	public ModelAndView index() {
		ModelAndView mv = new ModelAndView();
		mv.addObject("teams", teams);
		mv.setViewName("index");
		return mv;
	}
}
