package tn.esprit.tic.springbootproject.Repository;

import org.springframework.stereotype.Repository;
import tn.esprit.tic.springbootproject.Entities.Championnat;
import org.springframework.data.jpa.repository.JpaRepository;

@Repository
public interface ChampionnatRepository extends JpaRepository<Championnat, Long> {

}