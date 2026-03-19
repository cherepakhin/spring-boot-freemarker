package ru.perm.v.freemarker.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import ru.perm.v.freemarker.entity.Team;

import java.util.ArrayList;
import java.util.Optional;
import java.util.logging.Logger;

import static java.lang.String.format;
import static ru.perm.v.freemarker.db.DataBase.teams;


@Controller
@RequestMapping("/team")
public class TeamController {

	Logger logger = Logger.getLogger(this.getClass().getName());

	@GetMapping("/add_team")
	public ModelAndView formAddTeam() {
		ModelAndView mv = new ModelAndView();
		mv.setViewName("team/add_team");
		return mv;
	}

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

	@PostMapping("/add_team")
	public String addTeam(@RequestParam String teamName) {
		logger.info(format("Add team name: %s", teamName));
		Long newN = getNextTeamN();
		logger.info(format("newN: %s", newN));
		Team newTeam = new Team();
		newTeam.setN(newN);
		newTeam.setName(teamName);
		teams.add(newTeam);
		return "redirect:/";
	}

	public Long getNextTeamN() {
		Long n = teams.stream().mapToLong(t -> t.getN()).max().orElse(0L);
		return n + 1;
	}
}
