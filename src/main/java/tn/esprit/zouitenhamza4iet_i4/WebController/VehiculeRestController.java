package tn.esprit.zouitenhamza4iet_i4.WebController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.zouitenhamza4iet_i4.Domaine.Vehicule;
import tn.esprit.zouitenhamza4iet_i4.Services.IVehiculeService;
import tn.esprit.zouitenhamza4iet_i4.Services.Impls.VehiculeServiceImpl;

import java.util.List;

@Tag(name = "Vehicule", description = "Gestion de la flotte de vehicules")
@RestController
@RequestMapping("vehicules")
@RequiredArgsConstructor
public class VehiculeRestController {

    private final IVehiculeService vehiculeService;

    @Operation(summary = "Ajouter un vehicule")
    @PostMapping("add")
    public Vehicule create(@RequestBody Vehicule vehicule) {
        return vehiculeService.create(vehicule);
    }

    @Operation(summary = "Lister les vehicules")
    @GetMapping
    public List<Vehicule> findAll() {
        return vehiculeService.findAll();
    }

    @Operation(summary = "Afficher un vehicule par son id")
    @GetMapping("{id}")
    public Vehicule findById(@PathVariable("id") Long id) {
        return vehiculeService.findById(id);
    }

    @Operation(summary = "Modifier un vehicule")
    @PutMapping("{id}")
    public Vehicule update(@PathVariable("id") Long id, @RequestBody Vehicule vehicule) {
        return vehiculeService.update(id, vehicule);
    }

    @Operation(summary = "Supprimer un vehicule par son id")
    @DeleteMapping("{id}")
    public void deleteById(@PathVariable("id") Long id) {
        vehiculeService.deleteById(id);
    }


    @Operation(summary = "Affecter un vehicule a une agence")
    @PutMapping("/{idVehicule}/{idAgence}")
    Vehicule assignToAgence(@PathVariable Long idVehicule,@PathVariable Long idAgence) {
    return vehiculeService.assignToAgence(idVehicule,idAgence);
    }
    @Operation(summary = "Affecter un equipement a un vehicule")
    @PutMapping("/{idVehicule}/equipements/{idEquipement}")
    public Vehicule assignToEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeService.assignToEquipement(idVehicule, idEquipement);
    }
    @Operation(summary = "Desaffecter un vehicule de son agence")
    @PutMapping("unassignToAgence/{idVehicule}/{idAgence}")
    Vehicule unassignToAgence(@PathVariable Long idVehicule,@PathVariable Long idAgence){
        return vehiculeService.UnassignToAgence(idVehicule,idAgence);
    }
    @Operation(summary = "Retirer un equipement d'un vehicule")
    @PutMapping("UnassignToEquipement/{idVehicule}/{idAgence}")
    Vehicule UnassignToEquipement(@PathVariable Long idVehicule,@PathVariable Long idAgence){
        return vehiculeService.UnassignToEquipement(idVehicule,idAgence);
    }

    @Operation(summary = "Ajouter un vehicule et l'affecter a une agence")
    @PostMapping("addVehiculeAndAssignToAgence/{idAgence}")
    public Vehicule addVehiculeAndAssignToAgence(@RequestBody Vehicule vehicule,
                                                 @PathVariable("idAgence") Long idAgence) {
        return vehiculeService.addVehiculeAndAssignToAgence(vehicule, idAgence);
    }
}
