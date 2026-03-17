package ru.perm.v.freemarker.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;
import ru.perm.v.freemarker.entity.Team;

import java.util.Optional;

import static ru.perm.v.freemarker.db.DataBase.teams;

@Controller
@RequestMapping("/team")
public class TeamController {
	@GetMapping("/{n}")
	public ModelAndView findTeam(@PathVariable Long n) {
		ModelAndView mv = new ModelAndView();
		Optional<Team> found = teams.stream().filter(t -> t.getN().equals(n)).findFirst();
		if (found.isPresent()) {
			Team team = found.get();
			mv.addObject("team", team);
			mv.addObject("teamMembers", team.getMembers());
		}
		mv.setViewName("team"); // resource/template/team.ftlh
		return mv;
	}
}
