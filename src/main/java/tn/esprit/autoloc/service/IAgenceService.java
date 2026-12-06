package tn.esprit.autoloc.service;

import java.util.List;
import tn.esprit.autoloc.domain.Agence;

public interface IAgenceService {
    Agence create(Agence entite);
    Agence findById(Long id);
    List<Agence> findAll();
    Agence update(Long id, Agence entite);
    void deleteById(Long id);

    // Partie I - Recherches simples
    List<Agence> findByVille(String ville);

    // Partie II - Recherches partielles
    List<Agence> findByNomEndingWith(String suffixe);
}