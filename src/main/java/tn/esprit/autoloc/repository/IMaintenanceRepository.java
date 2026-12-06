package tn.esprit.autoloc.repository;

import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.domain.Maintenance;

public interface IMaintenanceRepository extends JpaRepository<Maintenance, Long> {
    // Partie V - Dates
    List<Maintenance> findByDateFinBetween(LocalDate dateDebut, LocalDate dateFin);
}
