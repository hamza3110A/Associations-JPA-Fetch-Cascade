package tn.esprit.zouitenhamza4iet_i4.WebController.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

/**
 * DTO renvoye par GET /maintenances/{id} : expose l'identifiant du vehicule
 * au lieu de l'objet Vehicule complet.
 */
@Getter
@Setter
public class MaintenanceDTO {
    private Long idMaintenance;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private String description;
    private Long idVehicule;
}
