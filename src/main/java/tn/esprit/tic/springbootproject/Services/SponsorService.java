package tn.esprit.tic.springbootproject.Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.tic.springbootproject.Entities.Sponsor;
import tn.esprit.tic.springbootproject.Repository.SponsorRepository;
import java.util.List;

@Service
public class SponsorService implements ISponsorService {

    @Autowired
    private SponsorRepository sponsorRepository;

    @Override
    public List<Sponsor> getAllSponsors() {
        return sponsorRepository.findAll();
    }

    @Override
    public Sponsor getSponsorById(Long id) {
        return sponsorRepository.findById(id).orElse(null);
    }

    @Override
    public Sponsor addSponsor(Sponsor s) {
        return sponsorRepository.save(s);
    }

    @Override
    public void deleteSponsor(Long id) {
        sponsorRepository.deleteById(id);
    }
}