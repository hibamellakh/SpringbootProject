package tn.esprit.tic.springbootproject.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tic.springbootproject.Entities.Championnat;
import tn.esprit.tic.springbootproject.Services.IChampionnatService;
import java.util.List;

@RestController
@RequestMapping("/championnats")
public class ChampionnatController {

    @Autowired
    private IChampionnatService championnatService;

    @GetMapping
    public List<Championnat> getAllChampionnat() {
        return championnatService.getAllChampionnat();
    }

    @GetMapping("/{id}")
    public Championnat getChampionnatById(@PathVariable Long id) {
        return championnatService.getChampionnatById(id);
    }

    @PostMapping
    public Championnat addChampionnat(@RequestBody Championnat c) {
        return championnatService.addChampionnat(c);
    }

    @DeleteMapping("/{id}")
    public void deleteChampionnat(@PathVariable Long id) {
        championnatService.deleteChampionnat(id);
    }
}