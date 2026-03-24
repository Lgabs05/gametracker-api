package com.meuprojeto.gametracker.service;

import com.meuprojeto.gametracker.entity.Game;
import com.meuprojeto.gametracker.repository.GameRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class GameService {

    private final GameRepository repository;

    public GameService(GameRepository repository) {
        this.repository = repository;
    }

    public Game save(Game game) {
        return repository.save(game);
    }

    public List<Game> findAll() {
        return repository.findAll();
    }

    public Game findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Game not found"));
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
