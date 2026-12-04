package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import tn.esprit.backend.dto.EntrepriseRequest;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.repository.EntrepriseRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EntrepriseServiceImplTest {

    @Mock
    private EntrepriseRepository entrepriseRepository;

    @InjectMocks
    private EntrepriseServiceImpl entrepriseService;

    @Test
    void testAddEntreprise() {
        EntrepriseRequest request = new EntrepriseRequest();
        request.setNom("Test");
        request.setAdresse("Tunis");

        Entreprise saved = new Entreprise();
        saved.setNom("Test");
        saved.setAdresse("Tunis");

        when(entrepriseRepository.save(any(Entreprise.class)))
                .thenReturn(saved);

        Entreprise result = entrepriseService.addEntreprise(request);

        assertEquals("Test", result.getNom());
        assertEquals("Tunis", result.getAdresse());
        verify(entrepriseRepository).save(any(Entreprise.class));
    }

    @Test
    void testUpdateEntreprise() {
        Long id = 1L;

        Entreprise existing = new Entreprise();
        existing.setId(id);
        existing.setNom("Ancien nom");
        existing.setAdresse("Ancienne adresse");

        EntrepriseRequest request = new EntrepriseRequest();
        request.setNom("Nouveau nom");
        request.setAdresse("Sousse");

        when(entrepriseRepository.findById(id))
                .thenReturn(Optional.of(existing));
        when(entrepriseRepository.save(existing))
                .thenReturn(existing);

        Entreprise result = entrepriseService.updateEntreprise(id, request);

        assertEquals("Nouveau nom", result.getNom());
        assertEquals("Sousse", result.getAdresse());
        verify(entrepriseRepository).findById(id);
        verify(entrepriseRepository).save(existing);
    }

    @Test
    void testUpdateEntrepriseNotFound() {
        Long id = 99L;

        EntrepriseRequest request = new EntrepriseRequest();
        request.setNom("Test");
        request.setAdresse("Tunis");

        when(entrepriseRepository.findById(id))
                .thenReturn(Optional.empty());

        assertThrows(RuntimeException.class,
                () -> entrepriseService.updateEntreprise(id, request));

        verify(entrepriseRepository).findById(id);
        verify(entrepriseRepository, never()).save(any(Entreprise.class));
    }

    @Test
    void testDeleteEntreprise() {
        Long id = 1L;

        entrepriseService.deleteEntreprise(id);

        verify(entrepriseRepository).deleteById(id);
    }

    @Test
    void testGetEntrepriseByIdFound() {
        Long id = 1L;
        Entreprise entreprise = new Entreprise();
        when(entrepriseRepository.findById(id))
                .thenReturn(Optional.of(entreprise));

        Entreprise result = entrepriseService.getEntrepriseById(id);

        assertSame(entreprise, result);
        verify(entrepriseRepository).findById(id);
    }

    @Test
    void testGetEntrepriseByIdNotFound() {
        Long id = 99L;

        when(entrepriseRepository.findById(id))
                .thenReturn(Optional.empty());

        Entreprise result = entrepriseService.getEntrepriseById(id);

        assertNull(result);
        verify(entrepriseRepository).findById(id);
    }

    @Test
    void testGetAllEntreprises() {
        List<Entreprise> entreprises = List.of(
                new Entreprise(),
                new Entreprise()
        );

        when(entrepriseRepository.findAll()).thenReturn(entreprises);

        List<Entreprise> result = entrepriseService.getAllEntreprises();

        assertSame(entreprises, result);
        assertEquals(2, result.size());
        verify(entrepriseRepository).findAll();
    }
}
