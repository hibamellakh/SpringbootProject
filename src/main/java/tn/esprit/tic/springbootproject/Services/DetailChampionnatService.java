package tn.esprit.tic.springbootproject.Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.tic.springbootproject.Entities.DetailChampionnat;
import tn.esprit.tic.springbootproject.Repository.DetailChampionnatRepository;
import java.util.List;

@Service
public class DetailChampionnatService implements IDetailChampionnatService {

    @Autowired
    private DetailChampionnatRepository detailChampionnatRepository;

    @Override
    public List<DetailChampionnat> getAllDetailChampionnat() {
        return detailChampionnatRepository.findAll();
    }

    @Override
    public DetailChampionnat getDetailChampionnatById(Long id) {
        return detailChampionnatRepository.findById(id).orElse(null);
    }

    @Override
    public DetailChampionnat addDetailChampionnat(DetailChampionnat d) {
        return detailChampionnatRepository.save(d);
    }

    @Override
    public void deleteDetailChampionnat(Long id) {
        detailChampionnatRepository.deleteById(id);
    }
}