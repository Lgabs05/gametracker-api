package com.meuprojeto.gametracker.controller;

import com.meuprojeto.gametracker.entity.Game;
import com.meuprojeto.gametracker.service.GameService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/games")
public class GameController {

    private final GameService service;

    public GameController(GameService service) {
        this.service = service;
    }

    @PostMapping
    public Game create(@RequestBody Game game) {
        return service.save(game);
    }

    @GetMapping
    public List<Game> list() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Game find(@PathVariable Long id) {
        return service.findById(id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}