package com.med.footballassistant.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.med.footballassistant.model.Team;

public interface TeamRepository extends JpaRepository<Team, Long> {}
