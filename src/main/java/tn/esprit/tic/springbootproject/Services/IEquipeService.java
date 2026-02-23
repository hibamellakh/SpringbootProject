package tn.esprit.tic.springbootproject.Services;

import tn.esprit.tic.springbootproject.Entities.Equipe;
import java.util.List;

public interface IEquipeService {
    List<Equipe> getAllEquipes();
    Equipe getEquipeById(Long id);
    Equipe addEquipe(Equipe e);
    void deleteEquipe(Long id);
}