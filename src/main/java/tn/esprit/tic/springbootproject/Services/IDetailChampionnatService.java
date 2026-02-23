package tn.esprit.tic.springbootproject.Services;

import tn.esprit.tic.springbootproject.Entities.DetailChampionnat;
import java.util.List;

public interface IDetailChampionnatService {
    List<DetailChampionnat> getAllDetailChampionnat();
    DetailChampionnat getDetailChampionnatById(Long id);
    DetailChampionnat addDetailChampionnat(DetailChampionnat d);
    void deleteDetailChampionnat(Long id);
}