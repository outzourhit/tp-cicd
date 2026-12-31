package com.exemple.taches;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class TacheController {

    private final TacheRepository taches;

    public TacheController(TacheRepository taches) {
        this.taches = taches;
    }

    @GetMapping("/")
    public String liste(Model model) {
        model.addAttribute("taches", taches.findAllByOrderByIdAsc());
        return "index";
    }

    @PostMapping("/taches")
    public String ajouter(@RequestParam String titre) {
        if (!titre.isBlank()) {
            taches.save(new Tache(titre.strip()));
        }
        return "redirect:/";
    }

    @PostMapping("/taches/{id}/basculer")
    public String basculer(@PathVariable Long id) {
        taches.findById(id).ifPresent(tache -> {
            tache.basculer();
            taches.save(tache);
        });
        return "redirect:/";
    }

    @PostMapping("/taches/{id}/supprimer")
    public String supprimer(@PathVariable Long id) {
        taches.deleteById(id);
        return "redirect:/";
    }
}
