package tn.esprit.tic.springbootproject.Repository;


import tn.esprit.tic.springbootproject.Entities.Pilote;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PiloteRepository extends JpaRepository<Pilote, Long> {
}
