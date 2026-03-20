package com.meuprojeto.gametracker.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Data
public class Game {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String genre;
    private int hoursPlayed;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "stats_id")
    private Stats stats;

    @OneToMany(mappedBy = "game", cascade = CascadeType.ALL)
    private List<PlaySession> sessions;
}