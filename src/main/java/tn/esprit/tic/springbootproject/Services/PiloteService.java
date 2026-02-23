package tn.esprit.tic.springbootproject.Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.tic.springbootproject.Entities.Pilote;
import tn.esprit.tic.springbootproject.Repository.PiloteRepository;
import java.util.List;

@Service
public class PiloteService implements IPiloteService {

    @Autowired
    private PiloteRepository piloteRepository;

    @Override
    public List<Pilote> getAllPilotes() {
        return piloteRepository.findAll();
    }

    @Override
    public Pilote getPiloteById(Long id) {
        return piloteRepository.findById(id).orElse(null);
    }

    @Override
    public Pilote addPilote(Pilote p) {
        return piloteRepository.save(p);
    }

    @Override
    public void deletePilote(Long id) {
        piloteRepository.deleteById(id);
    }
}