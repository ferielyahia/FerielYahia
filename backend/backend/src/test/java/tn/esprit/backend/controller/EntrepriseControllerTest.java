package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import tn.esprit.backend.dto.EntrepriseRequest;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.service.IEntrepriseService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EntrepriseControllerTest {

    @Mock
    private IEntrepriseService entrepriseService;

    @InjectMocks
    private EntrepriseController entrepriseController;

    @Test
    void testAddEntreprise() {
        EntrepriseRequest request = new EntrepriseRequest();
        request.setNom("Test");
        request.setAdresse("Tunis");

        Entreprise entreprise = mock(Entreprise.class);

        when(entrepriseService.addEntreprise(request))
                .thenReturn(entreprise);

        Entreprise result = entrepriseController.addEntreprise(request);

        assertSame(entreprise, result);
        verify(entrepriseService).addEntreprise(request);
    }

    @Test
    void testUpdateEntreprise() {
        Long id = 1L;
        EntrepriseRequest request = new EntrepriseRequest();
        request.setNom("Test modifié");
        request.setAdresse("Sousse");

        Entreprise entreprise = mock(Entreprise.class);

        when(entrepriseService.updateEntreprise(id, request))
                .thenReturn(entreprise);

        Entreprise result = entrepriseController.updateEntreprise(id, request);

        assertSame(entreprise, result);
        verify(entrepriseService).updateEntreprise(id, request);
    }

    @Test
    void testDeleteEntreprise() {
        Long id = 1L;

        entrepriseController.deleteEntreprise(id);

        verify(entrepriseService).deleteEntreprise(id);
    }

    @Test
    void testGetEntrepriseById() {
        Long id = 1L;
        Entreprise entreprise = mock(Entreprise.class);

        when(entrepriseService.getEntrepriseById(id))
                .thenReturn(entreprise);

        Entreprise result = entrepriseController.getEntrepriseById(id);

        assertSame(entreprise, result);
        verify(entrepriseService).getEntrepriseById(id);
    }

    @Test
    void testGetAllEntreprises() {
        List<Entreprise> entreprises = List.of(
                mock(Entreprise.class),
                mock(Entreprise.class)
        );

        when(entrepriseService.getAllEntreprises())
                .thenReturn(entreprises);

        List<Entreprise> result = entrepriseController.getAllEntreprises();

        assertSame(entreprises, result);
        assertEquals(2, result.size());
        verify(entrepriseService).getAllEntreprises();
    }
}
