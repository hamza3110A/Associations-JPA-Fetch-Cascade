package tn.esprit.zouitenhamza4iet_i4.Services.Impls;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.zouitenhamza4iet_i4.Domaine.Agence;
import tn.esprit.zouitenhamza4iet_i4.Domaine.Equipement;
import tn.esprit.zouitenhamza4iet_i4.Domaine.Vehicule;
import tn.esprit.zouitenhamza4iet_i4.Repository.IAgenceRepository;
import tn.esprit.zouitenhamza4iet_i4.Repository.IEquipementRepository;
import tn.esprit.zouitenhamza4iet_i4.Repository.IVehiculeRepository;
import tn.esprit.zouitenhamza4iet_i4.Services.IVehiculeService;
import tn.esprit.zouitenhamza4iet_i4.exception.ResourceNotFoundException;

import java.util.List;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

@Service
@RequiredArgsConstructor
public class VehiculeServiceImpl implements IVehiculeService {

    private final IVehiculeRepository vehiculeRepository;
    private final IAgenceRepository agenceRepository;
    private final IEquipementRepository equipementRepository;

    @Override
    public Vehicule create(Vehicule vehicule) {
        if (vehicule.getIdVehicule() != null) {
            throw new IllegalArgumentException("Un nouveau véhicule ne doit pas avoir d'identifiant");
        }
        verifier(vehicule);
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule findById(Long id) {
        return vehiculeRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Vehicule"));
    }

    @Override
    public List<Vehicule> findAll() {
        return vehiculeRepository.findAll();
    }

    @Override
    public Vehicule update(Long id, Vehicule vehicule) {
        Vehicule existant = findById(id);
        verifier(vehicule);
        // recopie des attributs modifiables, sans toucher à l'identifiant ni aux associations
        existant.setImmatriculation(vehicule.getImmatriculation());
        existant.setMarque(vehicule.getMarque());
        existant.setModele(vehicule.getModele());
        existant.setCategorie(vehicule.getCategorie());
        existant.setTarifJournalier(vehicule.getTarifJournalier());
        existant.setStatut(vehicule.getStatut());
        return vehiculeRepository.save(existant);
    }

    @Override
    public void deleteById(Long id) {
        if (!vehiculeRepository.existsById(id)) {
            throw new ResourceNotFoundException("Vehicule", id);
        }
        vehiculeRepository.deleteById(id);
    }

    @Override
    public Vehicule assignToAgence(Long idvehicule, Long idAgence) {
        Vehicule vehicule= findById (idvehicule);
        Agence agence = agenceRepository.findById(idAgence).orElseThrow(() -> new EntityNotFoundException("agence not found"));
        //affectation
        vehicule.setAgence(agence);
        return vehiculeRepository.save(vehicule);
    }

    // Règle de gestion : appelée à la création et à la modification
    private void verifier(Vehicule vehicule) {
        if (vehicule.getTarifJournalier() != null && vehicule.getTarifJournalier().signum() < 0) {
            throw new IllegalArgumentException("Le tarif journalier ne peut pas être négatif");
        }
    }
    public Vehicule assignToEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = findById(idVehicule);
        Equipement equipement = equipementRepository.findById(idEquipement)
                .orElseThrow(() -> new ResourceNotFoundException("Equipement", idEquipement));
        vehicule.getEquipements().add(equipement);
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule UnassignToAgence(Long idvehicule, Long idAgence) {
        Vehicule vehicule= findById (idvehicule);
        Agence agence = agenceRepository.findById(idAgence).orElseThrow(() -> new EntityNotFoundException("agence not found"));
        //affectation
        vehicule.setAgence(null);
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule UnassignToEquipement(Long idvehicule, Long idEquipement) {
        Vehicule vehicule = findById(idvehicule);
        Equipement equipement =equipementRepository.findById(idEquipement).orElseThrow(() -> new EntityNotFoundException("equipement not found"));
        vehicule.getEquipements().remove(equipement);
        return vehiculeRepository.save(vehicule);


    }

    @Override
    public Vehicule addVehiculeAndAssignToAgence(Vehicule vehicule, Long idAgence) {
        if (vehicule.getIdVehicule() != null) {
            throw new IllegalArgumentException("Un nouveau véhicule ne doit pas avoir d'identifiant");
        }
        verifier(vehicule);
        Agence agence = agenceRepository.findById(idAgence)
                .orElseThrow(() -> new ResourceNotFoundException("Agence", idAgence));
        // affectation de l'agence au vehicule (Vehicule est le cote proprietaire)
        vehicule.setAgence(agence);
        // save : ajoute le vehicule + ses nouveaux equipements grace au cascade PERSIST
        return vehiculeRepository.save(vehicule);
    }
}
