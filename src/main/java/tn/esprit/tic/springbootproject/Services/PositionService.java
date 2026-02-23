package tn.esprit.tic.springbootproject.Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.tic.springbootproject.Entities.Position;
import tn.esprit.tic.springbootproject.Repository.PositionRepository;
import java.util.List;

@Service
public class PositionService implements IPositionService {

    @Autowired
    private PositionRepository positionRepository;

    @Override
    public List<Position> getAllPositions() {
        return positionRepository.findAll();
    }

    @Override
    public Position getPositionById(Long id) {
        return positionRepository.findById(id).orElse(null);
    }

    @Override
    public Position addPosition(Position p) {
        return positionRepository.save(p);
    }

    @Override
    public void deletePosition(Long id) {
        positionRepository.deleteById(id);
    }
}