package tn.esprit.tic.springbootproject.Services;

import tn.esprit.tic.springbootproject.Entities.Pilote;
import java.util.List;

public interface IPiloteService {
    List<Pilote> getAllPilotes();
    Pilote getPiloteById(Long id);
    Pilote addPilote(Pilote p);
    void deletePilote(Long id);
}