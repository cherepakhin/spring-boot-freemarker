package ru.perm.v.freemarker.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;
import ru.perm.v.freemarker.entity.Team;

import java.util.Optional;
import java.util.logging.Logger;

import static java.lang.String.format;
import static ru.perm.v.freemarker.db.DataBase.teams;


@Controller
@RequestMapping("/team")
public class TeamController {

	Logger logger = Logger.getLogger(this.getClass().getName());

	@GetMapping("/{n}")
	public ModelAndView findTeam(@PathVariable String n) {
		String log = format("Get Team n = %s", n);
		logger.info(log);
		Long N = Long.parseLong(n);
		Optional<Team> found = teams.stream().filter(t -> t.getN().equals(N)).findFirst();
		if (found.isPresent()) {
			ModelAndView mv = new ModelAndView();
			Team team = found.get();
			logger.info(format("Found team: %s", team));
			mv.addObject("team", team);
			mv.addObject("teamMembers", team.getMembers());
			mv.setViewName("team/team"); // resource/template/team/team.ftlh
			return mv;
		} else {
			logger.info(format("Not found team: %s", N));
			ModelAndView mv = new ModelAndView();
			mv.addObject("n", N);
			mv.setViewName("team/team_not_found");
			return mv;
		}
	}
}
