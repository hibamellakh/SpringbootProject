package tn.esprit.tic.springbootproject.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tic.springbootproject.Entities.Sponsor;
import tn.esprit.tic.springbootproject.Services.ISponsorService;
import java.util.List;

@RestController
@RequestMapping("/sponsors")
public class SponsorController {

    @Autowired
    private ISponsorService sponsorService;

    @GetMapping
    public List<Sponsor> getAllSponsors() {
        return sponsorService.getAllSponsors();
    }

    @GetMapping("/{id}")
    public Sponsor getSponsorById(@PathVariable Long id) {
        return sponsorService.getSponsorById(id);
    }

    @PostMapping
    public Sponsor addSponsor(@RequestBody Sponsor s) {
        return sponsorService.addSponsor(s);
    }

    @DeleteMapping("/{id}")
    public void deleteSponsor(@PathVariable Long id) {
        sponsorService.deleteSponsor(id);
    }
}