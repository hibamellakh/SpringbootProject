package tn.esprit.tic.springbootproject.Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.tic.springbootproject.Entities.Championnat;
import tn.esprit.tic.springbootproject.Repository.ChampionnatRepository;
import java.util.List;

@Service
public class ChampionnatService implements IChampionnatService {

    @Autowired
    private ChampionnatRepository championnatRepository;

    @Override
    public List<Championnat> getAllChampionnat() {
        return championnatRepository.findAll();
    }

    @Override
    public Championnat getChampionnatById(Long id) {
        return championnatRepository.findById(id).orElse(null);
    }

    @Override
    public Championnat addChampionnat(Championnat c) {
        return championnatRepository.save(c);
    }

    @Override
    public void deleteChampionnat(Long id) {
        championnatRepository.deleteById(id);
    }
}