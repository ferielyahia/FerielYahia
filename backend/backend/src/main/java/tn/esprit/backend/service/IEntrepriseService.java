package tn.esprit.backend.service;

import tn.esprit.backend.dto.EntrepriseRequest;
import tn.esprit.backend.entity.Entreprise;

import java.util.List;

public interface IEntrepriseService {

    Entreprise addEntreprise(EntrepriseRequest request);

    Entreprise updateEntreprise(Long id, EntrepriseRequest request);

    void deleteEntreprise(Long id);

    Entreprise getEntrepriseById(Long id);

    List<Entreprise> getAllEntreprises();
}
