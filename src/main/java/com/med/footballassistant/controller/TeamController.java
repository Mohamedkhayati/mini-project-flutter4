package com.med.footballassistant.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.med.footballassistant.model.Team;
import com.med.footballassistant.service.TeamService;

@RestController
@RequestMapping("/api/teams")
public class TeamController {
    @Autowired private TeamService teamService;
    @GetMapping public List<Team> all() { return teamService.getAllTeams(); }
    @PostMapping public Team add(@RequestBody Team t) { return teamService.createTeam(t); }
    @GetMapping("/{id}") public Team get(@PathVariable Long id) { return teamService.getTeam(id); }
    @DeleteMapping("/{id}") public void delete(@PathVariable Long id) { teamService.deleteTeam(id); }
}
