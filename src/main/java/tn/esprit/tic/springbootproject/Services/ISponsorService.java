package tn.esprit.tic.springbootproject.Services;

import tn.esprit.tic.springbootproject.Entities.Sponsor;
import java.util.List;

public interface ISponsorService {
    List<Sponsor> getAllSponsors();
    Sponsor getSponsorById(Long id);
    Sponsor addSponsor(Sponsor s);
    void deleteSponsor(Long id);
}