package com.meuprojeto.gametracker.repository;

import com.meuprojeto.gametracker.entity.Game;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GameRepository extends JpaRepository<Game, Long> {
}