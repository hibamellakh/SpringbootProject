package tn.esprit.tic.springbootproject.Services;

import tn.esprit.tic.springbootproject.Entities.Championnat;
import java.util.List;

public interface IChampionnatService {
    List<Championnat> getAllChampionnat();
    Championnat getChampionnatById(Long id);
    Championnat addChampionnat(Championnat c);
    void deleteChampionnat(Long id);
}