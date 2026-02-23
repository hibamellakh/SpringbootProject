package tn.esprit.tic.springbootproject.Services;

import tn.esprit.tic.springbootproject.Entities.Contrat;
import java.util.List;

public interface IContratService {
    List<Contrat> getAllContrats();
    Contrat getContratById(Long id);
    Contrat addContrat(Contrat c);
    void deleteContrat(Long id);
}