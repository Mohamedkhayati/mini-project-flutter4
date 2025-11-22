package com.med.footballassistant.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.med.footballassistant.model.Team;
import com.med.footballassistant.repository.TeamRepository;
import com.med.footballassistant.service.TeamService;

@Service
public class TeamServiceImpl implements TeamService {
    @Autowired private TeamRepository repo;
    public List<Team> getAllTeams() { return repo.findAll(); }
    public Team createTeam(Team team) { return repo.save(team); }
    public Team getTeam(Long id) { return repo.findById(id).orElse(null); }
    public void deleteTeam(Long id) { repo.deleteById(id); }
}
