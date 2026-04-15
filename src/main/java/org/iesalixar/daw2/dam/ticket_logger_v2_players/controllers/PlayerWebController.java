package org.iesalixar.daw2.dam.ticket_logger_v2_players.controllers;

import org.iesalixar.daw2.dam.ticket_logger_v2_players.entities.Player;
import org.iesalixar.daw2.dam.ticket_logger_v2_players.repositories.PlayerRepository;
import org.iesalixar.daw2.dam.ticket_logger_v2_players.repositories.TeamRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/players")
public class PlayerWebController {

    @Autowired
    private PlayerRepository playerRepository;

    @Autowired
    private TeamRepository teamRepository;

    @GetMapping
    public String listPlayers(Model model) {
        model.addAttribute("players", playerRepository.findAll());
        return "players/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        // Usamos "playerDTO" para que coincida con tu th:object
        model.addAttribute("playerDTO", new Player());
        model.addAttribute("teams", teamRepository.findAll());
        return "players/form";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Player player = playerRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("ID inválido: " + id));

        // Aquí está la clave: pasarlo como "playerDTO"
        model.addAttribute("playerDTO", player);
        model.addAttribute("teams", teamRepository.findAll());
        return "players/form";
    }

    @PostMapping("/save")
    public String savePlayer(@ModelAttribute("playerDTO") Player player) {
        playerRepository.save(player);
        return "redirect:/players";
    }

    @GetMapping("/delete/{id}")
    public String deletePlayer(@PathVariable Long id) {
        playerRepository.deleteById(id);
        return "redirect:/players";
    }
}