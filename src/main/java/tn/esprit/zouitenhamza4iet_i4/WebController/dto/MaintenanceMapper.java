package tn.esprit.zouitenhamza4iet_i4.WebController.dto;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.zouitenhamza4iet_i4.Domaine.Maintenance;

/**
 * Mapper MapStruct : l'implementation est generee a la compilation
 * et declaree comme bean Spring (componentModel = "spring").
 */
@Mapper(componentModel = "spring")
public interface MaintenanceMapper {

    // idMaintenance, dateDebut, dateFin et description ont le meme nom des deux cotes : mappes automatiquement
    @Mapping(target = "idVehicule", source = "vehicule.idVehicule")
    MaintenanceDTO toDto(Maintenance maintenance);
}
