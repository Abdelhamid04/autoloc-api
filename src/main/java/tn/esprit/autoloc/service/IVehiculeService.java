package tn.esprit.autoloc.service;

import java.math.BigDecimal;
import java.util.List;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.Vehicule;

public interface IVehiculeService {
    Vehicule create(Vehicule entite);
    Vehicule findById(Long id);
    List<Vehicule> findAll();
    Vehicule update(Long id, Vehicule entite);
    Vehicule affecterVehicule(Long idVehicule, Long idAgence);
    Vehicule affecterEquipement(Long idVehicule, Long idEquipement);
    Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement);
    void deleteById(Long id);
    List<Vehicule> findByMarque(String marque);
    List<Vehicule> findByCategorie(CategorieVehicule categorie);
    List<Vehicule> findDisponibles();

    // Partie II - Recherches partielles
    List<Vehicule> findByMarqueContaining(String marque);
    List<Vehicule> findByModeleStartingWith(String prefixe);

    // Partie III - Comparaisons numériques
    List<Vehicule> findByTarifSuperieurA(BigDecimal tarif);
    List<Vehicule> findByTarifInferieurA(BigDecimal tarif);
    List<Vehicule> findByTarifSuperieurOuEgalA(BigDecimal tarif);

    // Partie IV - Combinaison de plusieurs critères
    List<Vehicule> findByMarqueDisponibles(String marque);
    List<Vehicule> findByCategories(CategorieVehicule categorie1, CategorieVehicule categorie2);
    List<Vehicule> findByMarqueEtTarifInferieurA(String marque, BigDecimal tarif);

    // Partie VI - Tri des résultats
    List<Vehicule> findDisponiblesTriesParTarifAsc();
    List<Vehicule> findAllTriesParTarifDesc();
}