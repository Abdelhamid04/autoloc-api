package tn.esprit.autoloc.service;

import java.math.BigDecimal;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.repository.IAgenceRepository;
import tn.esprit.autoloc.repository.IEquipementRepository;
import tn.esprit.autoloc.repository.IVehiculeRepository;

@Service
@RequiredArgsConstructor
public class VehiculeServiceImpl implements IVehiculeService {

    private final IVehiculeRepository vehiculeRepository;
    private final IAgenceRepository agenceRepository;
    private final IEquipementRepository equipementRepository;

    @Override
    public Vehicule create(Vehicule vehicule) {
        if (vehicule.getIdVehicule() != null) {
            throw new IllegalArgumentException("Un nouveau vehicule ne doit pas avoir d'identifiant");
        }
        if (vehicule.getTarifJournalier() != null && vehicule.getTarifJournalier().compareTo(java.math.BigDecimal.ZERO) < 0) { throw new IllegalArgumentException("Le tarif journalier ne peut pas être négatif"); }
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule findById(Long id) {
        return vehiculeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicule", id));
    }

    @Override
    public List<Vehicule> findAll() {
        return vehiculeRepository.findAll();
    }

    @Override
    public Vehicule update(Long id, Vehicule vehicule) {
        Vehicule existant = findById(id);
        if (vehicule.getTarifJournalier() != null && vehicule.getTarifJournalier().compareTo(java.math.BigDecimal.ZERO) < 0) { throw new IllegalArgumentException("Le tarif journalier ne peut pas être négatif"); }
        
        existant.setImmatriculation(vehicule.getImmatriculation());
        existant.setMarque(vehicule.getMarque());
        existant.setModele(vehicule.getModele());
        existant.setCategorie(vehicule.getCategorie());
        existant.setTarifJournalier(vehicule.getTarifJournalier());
        existant.setStatut(vehicule.getStatut());
        existant.setAgence(vehicule.getAgence());

        return vehiculeRepository.save(existant);
    }

    @Override
    public Vehicule affecterVehicule(Long idVehicule, Long idAgence) {
        Vehicule vehicule = findById(idVehicule);
        Agence agence = agenceRepository.findById(idAgence)
                .orElseThrow(() -> new ResourceNotFoundException("Agence", idAgence));
        vehicule.setAgence(agence);
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule affecterEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = findById(idVehicule);
        Equipement equipement = equipementRepository.findById(idEquipement)
                .orElseThrow(() -> new ResourceNotFoundException("Equipement", idEquipement));
        if (vehicule.getEquipements().stream()
                .noneMatch(affecte -> affecte.getIdEquipement().equals(idEquipement))) {
            vehicule.getEquipements().add(equipement);
        }
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = findById(idVehicule);
        Equipement equipement = equipementRepository.findById(idEquipement)
                .orElseThrow(() -> new ResourceNotFoundException("Equipement", idEquipement));
        vehicule.getEquipements().removeIf(affecte ->
                affecte.getIdEquipement().equals(equipement.getIdEquipement()));
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public void deleteById(Long id) {
        if (!vehiculeRepository.existsById(id)) {
            throw new ResourceNotFoundException("Vehicule", id);
        }
        vehiculeRepository.deleteById(id);
    }

    @Override
    public List<Vehicule> findByMarque(String marque) {
        validateTextParam(marque, "La marque est obligatoire");
        return vehiculeRepository.findByMarque(marque.trim());
    }

    @Override
    public List<Vehicule> findByCategorie(CategorieVehicule categorie) {
        if (categorie == null) {
            throw new IllegalArgumentException("La catégorie est obligatoire");
        }
        return vehiculeRepository.findByCategorie(categorie);
    }

    @Override
    public List<Vehicule> findDisponibles() {
        return vehiculeRepository.findByStatut(StatutVehicule.DISPONIBLE);
    }

    @Override
    public List<Vehicule> findByMarqueContaining(String marque) {
        validateTextParam(marque, "La chaîne de recherche pour la marque est obligatoire");
        return vehiculeRepository.findByMarqueContaining(marque.trim());
    }

    @Override
    public List<Vehicule> findByModeleStartingWith(String prefixe) {
        validateTextParam(prefixe, "Le préfixe du modèle est obligatoire");
        return vehiculeRepository.findByModeleStartingWith(prefixe.trim());
    }

    @Override
    public List<Vehicule> findByTarifSuperieurA(BigDecimal tarif) {
        validateTarifParam(tarif);
        return vehiculeRepository.findByTarifJournalierGreaterThan(tarif);
    }

    @Override
    public List<Vehicule> findByTarifInferieurA(BigDecimal tarif) {
        validateTarifParam(tarif);
        return vehiculeRepository.findByTarifJournalierLessThan(tarif);
    }

    @Override
    public List<Vehicule> findByTarifSuperieurOuEgalA(BigDecimal tarif) {
        validateTarifParam(tarif);
        return vehiculeRepository.findByTarifJournalierGreaterThanEqual(tarif);
    }

    @Override
    public List<Vehicule> findByMarqueDisponibles(String marque) {
        validateTextParam(marque, "La marque est obligatoire");
        return vehiculeRepository.findByMarqueAndStatut(marque.trim(), StatutVehicule.DISPONIBLE);
    }

    @Override
    public List<Vehicule> findByCategories(CategorieVehicule categorie1, CategorieVehicule categorie2) {
        if (categorie1 == null || categorie2 == null) {
            throw new IllegalArgumentException("Les deux catégories sont obligatoires");
        }
        return vehiculeRepository.findByCategorieOrCategorie(categorie1, categorie2);
    }

    @Override
    public List<Vehicule> findByMarqueEtTarifInferieurA(String marque, BigDecimal tarif) {
        validateTextParam(marque, "La marque est obligatoire");
        validateTarifParam(tarif);
        return vehiculeRepository.findByMarqueAndTarifJournalierLessThan(marque.trim(), tarif);
    }

    @Override
    public List<Vehicule> findDisponiblesTriesParTarifAsc() {
        return vehiculeRepository.findByStatutOrderByTarifJournalierAsc(StatutVehicule.DISPONIBLE);
    }

    @Override
    public List<Vehicule> findAllTriesParTarifDesc() {
        return vehiculeRepository.findAllByOrderByTarifJournalierDesc();
    }

    private void validateTextParam(String value, String message) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(message);
        }
    }

    private void validateTarifParam(BigDecimal tarif) {
        if (tarif == null || tarif.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Le tarif journalier doit être positif ou nul");
        }
    }
}