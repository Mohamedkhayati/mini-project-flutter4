package com.med.footballassistant.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.med.footballassistant.model.Player;

public interface PlayerRepository extends JpaRepository<Player, Long> {}
