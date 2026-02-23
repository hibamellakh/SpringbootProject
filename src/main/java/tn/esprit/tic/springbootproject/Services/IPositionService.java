package tn.esprit.tic.springbootproject.Services;

import tn.esprit.tic.springbootproject.Entities.Position;
import java.util.List;

public interface IPositionService {
    List<Position> getAllPositions();
    Position getPositionById(Long id);
    Position addPosition(Position p);
    void deletePosition(Long id);
}