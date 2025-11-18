package com.mahotsav.cricket.controller;

import com.mahotsav.cricket.model.Player;
import com.mahotsav.cricket.model.Team;
import com.mahotsav.cricket.repository.TeamRepository;
import com.mahotsav.cricket.service.PlayerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/players")
public class PlayerController {

    @Autowired
    private PlayerService playerService;

    @GetMapping
    public List<Player> getAllPlayers() {
        return playerService.getAllPlayers();
    }

    @GetMapping("/{id}")
    public Player getPlayer(@PathVariable Long id) {
        return playerService.getPlayerById(id).orElse(null);
    }

    @Autowired
    private TeamRepository teamRepository; // or service

    @PostMapping
    public Player addPlayer(@RequestBody Player player) {
        Long teamId = player.getTeam().getId();
        Team team = teamRepository.findById(teamId)
                      .orElseThrow(() -> new RuntimeException("Team not found"));
        player.setTeam(team); // set full team object
        return playerService.savePlayer(player);
    }

    @PutMapping("/{id}")
    public Player updatePlayer(@PathVariable Long id, @RequestBody Player updatedPlayer) {
        Long teamId = updatedPlayer.getTeam().getId();
        Team team = teamRepository.findById(teamId)
                      .orElseThrow(() -> new RuntimeException("Team not found"));
        updatedPlayer.setTeam(team);
        updatedPlayer.setId(id);
        return playerService.savePlayer(updatedPlayer);
    }

    @DeleteMapping("/{id}")
    public void deletePlayer(@PathVariable Long id) {
        playerService.deletePlayer(id);
    }
}
