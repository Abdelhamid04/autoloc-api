package tn.esprit.autoloc.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.domain.Agence;

public interface IAgenceRepository extends JpaRepository<Agence, Long> {
    List<Agence> findByVille(String ville);

    // Partie II - Recherches partielles
    List<Agence> findByNomEndingWith(String suffixe);
}
