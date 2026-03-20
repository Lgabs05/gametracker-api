package com.meuprojeto.gametracker.entity;

import jakarta.persistence.*;
import lombok.Data;
import com.fasterxml.jackson.annotation.JsonIgnore;

import java.time.LocalDateTime;

@Entity
@Data
public class PlaySession {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime date;
    private int durationMinutes;

    @ManyToOne
    @JoinColumn(name = "game_id")
    @JsonIgnore
    private Game game;
}