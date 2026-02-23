package tn.esprit.tic.springbootproject.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tic.springbootproject.Entities.DetailChampionnat;
import tn.esprit.tic.springbootproject.Services.IDetailChampionnatService;
import java.util.List;

@RestController
@RequestMapping("/detailchampionnats")
public class DetailChampionnatController {

    @Autowired
    private IDetailChampionnatService detailChampionnatService;

    @GetMapping
    public List<DetailChampionnat> getAllDetailChampionnat() {
        return detailChampionnatService.getAllDetailChampionnat();
    }

    @GetMapping("/{id}")
    public DetailChampionnat getDetailChampionnatById(@PathVariable Long id) {
        return detailChampionnatService.getDetailChampionnatById(id);
    }

    @PostMapping
    public DetailChampionnat addDetailChampionnat(@RequestBody DetailChampionnat d) {
        return detailChampionnatService.addDetailChampionnat(d);
    }

    @DeleteMapping("/{id}")
    public void deleteDetailChampionnat(@PathVariable Long id) {
        detailChampionnatService.deleteDetailChampionnat(id);
    }
}