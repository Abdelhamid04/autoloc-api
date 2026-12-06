package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.service.IVehiculeService;
import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/vehicules")
@RequiredArgsConstructor
@Tag(name = "Véhicules")
public class VehiculeController {
    private final IVehiculeService service;
    @GetMapping @Operation(summary = "Lister les véhicules") @ApiResponse(responseCode = "200", description = "Liste des ressources") public List<Vehicule> findAll() { return service.findAll(); }
    @GetMapping("/{id}") @Operation(summary = "Consulter un véhicule") @ApiResponse(responseCode = "404", description = "Ressource introuvable") public Vehicule findById(@Parameter(description = "Identifiant de la ressource") @PathVariable Long id) { return service.findById(id); }
    @PostMapping @ResponseStatus(HttpStatus.CREATED) @Operation(summary = "Créer un véhicule") @ApiResponse(responseCode = "201", description = "Ressource créée") @ApiResponse(responseCode = "400", description = "Données invalides") public Vehicule create(@RequestBody Vehicule value) { return service.create(value); }
    @PutMapping("/{id}") @Operation(summary = "Modifier un véhicule") @ApiResponse(responseCode = "200", description = "Ressource modifiée") @ApiResponse(responseCode = "404", description = "Ressource introuvable") public Vehicule update(@Parameter(description = "Identifiant de la ressource") @PathVariable Long id, @RequestBody Vehicule value) { return service.update(id, value); }
    @PutMapping("/{idVehicule}/agence/{idAgence}") @Operation(summary = "Affecter un véhicule à une agence") @ApiResponse(responseCode = "200", description = "Véhicule affecté") @ApiResponse(responseCode = "404", description = "Ressource introuvable") public Vehicule affecterAgence(@PathVariable Long idVehicule, @PathVariable Long idAgence) { return service.affecterVehicule(idVehicule, idAgence); }
    @PutMapping("/{idVehicule}/equipements/{idEquipement}") @Operation(summary = "Affecter un équipement à un véhicule") @ApiResponse(responseCode = "200", description = "Équipement affecté") @ApiResponse(responseCode = "404", description = "Ressource introuvable") public Vehicule affecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) { return service.affecterEquipement(idVehicule, idEquipement); }
    @DeleteMapping("/{idVehicule}/equipements/{idEquipement}") @Operation(summary = "Désaffecter un équipement d'un véhicule") @ApiResponse(responseCode = "200", description = "Équipement désaffecté") @ApiResponse(responseCode = "404", description = "Ressource introuvable") public Vehicule desaffecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) { return service.desaffecterEquipement(idVehicule, idEquipement); }
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) @Operation(summary = "Supprimer un véhicule") @ApiResponse(responseCode = "204", description = "Ressource supprimée") @ApiResponse(responseCode = "404", description = "Ressource introuvable") public void delete(@Parameter(description = "Identifiant de la ressource") @PathVariable Long id) { service.deleteById(id); }

    @GetMapping("/marque")
    @Operation(summary = "Rechercher les véhicules par marque précise")
    @ApiResponse(responseCode = "200", description = "Liste des véhicules correspondants")
    @ApiResponse(responseCode = "400", description = "Paramètre invalide")
    public List<Vehicule> findByMarque(@Parameter(description = "Marque exacte du véhicule", example = "Toyota") @RequestParam String marque) {
        return service.findByMarque(marque);
    }

    @GetMapping("/categorie")
    @Operation(summary = "Rechercher les véhicules par catégorie")
    @ApiResponse(responseCode = "200", description = "Liste des véhicules correspondants")
    @ApiResponse(responseCode = "400", description = "Paramètre invalide")
    public List<Vehicule> findByCategorie(@Parameter(description = "Catégorie du véhicule", example = "SUV") @RequestParam CategorieVehicule categorie) {
        return service.findByCategorie(categorie);
    }

    @GetMapping("/disponibles")
    @Operation(summary = "Rechercher les véhicules disponibles")
    @ApiResponse(responseCode = "200", description = "Liste des véhicules ayant le statut DISPONIBLE")
    public List<Vehicule> findDisponibles() {
        return service.findDisponibles();
    }

    @GetMapping("/marque-contient")
    @Operation(summary = "Rechercher les véhicules dont la marque contient une chaîne")
    @ApiResponse(responseCode = "200", description = "Liste des véhicules correspondants")
    @ApiResponse(responseCode = "400", description = "Paramètre invalide")
    public List<Vehicule> findByMarqueContaining(@Parameter(description = "Chaîne contenue dans la marque", example = "Toy") @RequestParam String marque) {
        return service.findByMarqueContaining(marque);
    }

    @GetMapping("/modele-commence")
    @Operation(summary = "Rechercher les véhicules dont le modèle commence par une chaîne")
    @ApiResponse(responseCode = "200", description = "Liste des véhicules correspondants")
    @ApiResponse(responseCode = "400", description = "Paramètre invalide")
    public List<Vehicule> findByModeleStartingWith(@Parameter(description = "Préfixe du modèle", example = "Cor") @RequestParam String prefixe) {
        return service.findByModeleStartingWith(prefixe);
    }

    @GetMapping("/tarif-superieur")
    @Operation(summary = "Rechercher les véhicules dont le tarif est supérieur à un seuil")
    @ApiResponse(responseCode = "200", description = "Liste des véhicules correspondants")
    @ApiResponse(responseCode = "400", description = "Paramètre invalide")
    public List<Vehicule> findByTarifSuperieurA(@Parameter(description = "Tarif minimal exclusif (DT)", example = "100") @RequestParam(defaultValue = "100") BigDecimal tarif) {
        return service.findByTarifSuperieurA(tarif);
    }

    @GetMapping("/tarif-inferieur")
    @Operation(summary = "Rechercher les véhicules dont le tarif est inférieur à un seuil")
    @ApiResponse(responseCode = "200", description = "Liste des véhicules correspondants")
    @ApiResponse(responseCode = "400", description = "Paramètre invalide")
    public List<Vehicule> findByTarifInferieurA(@Parameter(description = "Tarif maximal exclusif (DT)", example = "50") @RequestParam(defaultValue = "50") BigDecimal tarif) {
        return service.findByTarifInferieurA(tarif);
    }

    @GetMapping("/tarif-superieur-egal")
    @Operation(summary = "Rechercher les véhicules dont le tarif est supérieur ou égal à un seuil")
    @ApiResponse(responseCode = "200", description = "Liste des véhicules correspondants")
    @ApiResponse(responseCode = "400", description = "Paramètre invalide")
    public List<Vehicule> findByTarifSuperieurOuEgalA(@Parameter(description = "Tarif minimal inclusif (DT)", example = "80") @RequestParam(defaultValue = "80") BigDecimal tarif) {
        return service.findByTarifSuperieurOuEgalA(tarif);
    }

    @GetMapping("/marque-disponibles")
    @Operation(summary = "Rechercher les véhicules d'une marque donnée ayant le statut DISPONIBLE")
    @ApiResponse(responseCode = "200", description = "Liste des véhicules correspondants")
    @ApiResponse(responseCode = "400", description = "Paramètre invalide")
    public List<Vehicule> findByMarqueDisponibles(@Parameter(description = "Marque du véhicule", example = "Toyota") @RequestParam String marque) {
        return service.findByMarqueDisponibles(marque);
    }

    @GetMapping("/categories")
    @Operation(summary = "Rechercher les véhicules appartenant à l'une des deux catégories")
    @ApiResponse(responseCode = "200", description = "Liste des véhicules correspondants")
    @ApiResponse(responseCode = "400", description = "Paramètre invalide")
    public List<Vehicule> findByCategories(
            @Parameter(description = "Première catégorie", example = "SUV") @RequestParam(defaultValue = "SUV") CategorieVehicule categorie1,
            @Parameter(description = "Deuxième catégorie", example = "BERLINE") @RequestParam(defaultValue = "BERLINE") CategorieVehicule categorie2) {
        return service.findByCategories(categorie1, categorie2);
    }

    @GetMapping("/marque-tarif-inferieur")
    @Operation(summary = "Rechercher les véhicules d'une marque donnée dont le tarif est inférieur à un seuil")
    @ApiResponse(responseCode = "200", description = "Liste des véhicules correspondants")
    @ApiResponse(responseCode = "400", description = "Paramètre invalide")
    public List<Vehicule> findByMarqueEtTarifInferieurA(
            @Parameter(description = "Marque du véhicule", example = "Toyota") @RequestParam String marque,
            @Parameter(description = "Tarif maximal exclusif (DT)", example = "100") @RequestParam(defaultValue = "100") BigDecimal tarif) {
        return service.findByMarqueEtTarifInferieurA(marque, tarif);
    }

    @GetMapping("/disponibles/tri-tarif-asc")
    @Operation(summary = "Afficher les véhicules disponibles classés par tarif croissant")
    @ApiResponse(responseCode = "200", description = "Liste des véhicules disponibles triés par tarif croissant")
    public List<Vehicule> findDisponiblesTriesParTarifAsc() {
        return service.findDisponiblesTriesParTarifAsc();
    }

    @GetMapping("/tri-tarif-desc")
    @Operation(summary = "Afficher les véhicules classés par tarif décroissant")
    @ApiResponse(responseCode = "200", description = "Liste des véhicules triés par tarif décroissant")
    public List<Vehicule> findAllTriesParTarifDesc() {
        return service.findAllTriesParTarifDesc();
    }
}
