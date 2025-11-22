package com.med.footballassistant.service;

import java.util.List;

import com.med.footballassistant.model.Team;

public interface TeamService {
    List<Team> getAllTeams();
    Team createTeam(Team team);
    Team getTeam(Long id);
    void deleteTeam(Long id);
}
