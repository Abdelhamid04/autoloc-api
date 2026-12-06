package tn.esprit.autoloc.service;

import java.time.LocalDate;
import java.util.List;
import tn.esprit.autoloc.domain.Maintenance;

public interface IMaintenanceService {
    Maintenance create(Maintenance entite);
    Maintenance findById(Long id);
    List<Maintenance> findAll();
    Maintenance update(Long id, Maintenance entite);
    void deleteById(Long id);

    // Partie V - Dates
    List<Maintenance> findByDateFinEntre(LocalDate dateDebut, LocalDate dateFin);
}