package com.meuprojeto.gametracker.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Stats {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private double kd;
    private double headshotRate;
    private double winRate;
}