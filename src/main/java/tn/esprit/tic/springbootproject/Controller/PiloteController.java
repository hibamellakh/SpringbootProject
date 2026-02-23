package tn.esprit.tic.springbootproject.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tic.springbootproject.Entities.Pilote;
import tn.esprit.tic.springbootproject.Services.IPiloteService;
import java.util.List;

@RestController
@RequestMapping("/pilotes")
public class PiloteController {

    @Autowired
    private IPiloteService piloteService;

    @GetMapping
    public List<Pilote> getAllPilotes() {
        return piloteService.getAllPilotes();
    }

    @GetMapping("/{id}")
    public Pilote getPiloteById(@PathVariable Long id) {
        return piloteService.getPiloteById(id);
    }

    @PostMapping
    public Pilote addPilote(@RequestBody Pilote p) {
        return piloteService.addPilote(p);
    }

    @DeleteMapping("/{id}")
    public void deletePilote(@PathVariable Long id) {
        piloteService.deletePilote(id);
    }
}