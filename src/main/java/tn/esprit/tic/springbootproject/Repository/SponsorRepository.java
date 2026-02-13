package tn.esprit.tic.springbootproject.Repository;

import tn.esprit.tic.springbootproject.Entities.Sponsor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SponsorRepository extends JpaRepository<Sponsor, Long> {
}
