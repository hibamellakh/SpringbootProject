package tn.esprit.tic.springbootproject.Repository;
import tn.esprit.tic.springbootproject.Entities.Equipe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EquipeRepository extends JpaRepository<Equipe, Long> {
}
