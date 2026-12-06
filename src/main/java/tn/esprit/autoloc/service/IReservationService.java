package tn.esprit.autoloc.service;

import java.time.LocalDate;
import java.util.List;
import tn.esprit.autoloc.domain.Reservation;

public interface IReservationService {
    Reservation create(Reservation entite);
    Reservation findById(Long id);
    List<Reservation> findAll();
    Reservation update(Long id, Reservation entite);
    void deleteById(Long id);

    // Partie V - Dates
    List<Reservation> findByDateDebutApres(LocalDate date);
    List<Reservation> findByDateFinAvant(LocalDate date);
}