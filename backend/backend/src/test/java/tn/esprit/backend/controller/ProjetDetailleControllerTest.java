
package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.service.IProjetDetailleService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetDetailleControllerTest {

    @Mock
    private IProjetDetailleService projetDetailleService;

    @InjectMocks
    private ProjetDetailleController projetDetailleController;

    @Test
    void testAddProjetDetaille() {
        ProjetDetaille projetDetaille = new ProjetDetaille();
        when(projetDetailleService.addProjetDetaille(projetDetaille))
                .thenReturn(projetDetaille);

        ProjetDetaille result =
                projetDetailleController.addProjetDetaille(projetDetaille);

        assertNotNull(result);
        verify(projetDetailleService).addProjetDetaille(projetDetaille);
    }

    @Test
    void testUpdateProjetDetaille() {
        ProjetDetaille projetDetaille = new ProjetDetaille();
        when(projetDetailleService.updateProjetDetaille(projetDetaille))
                .thenReturn(projetDetaille);

        ProjetDetaille result =
                projetDetailleController.updateProjetDetaille(projetDetaille);

        assertNotNull(result);
        verify(projetDetailleService).updateProjetDetaille(projetDetaille);
    }

    @Test
    void testDeleteProjetDetaille() {
        Long id = 1L;

        projetDetailleController.deleteProjetDetaille(id);

        verify(projetDetailleService).deleteProjetDetaille(id);
    }

    @Test
    void testGetProjetDetailleById() {
        Long id = 1L;
        ProjetDetaille projetDetaille = new ProjetDetaille();

        when(projetDetailleService.getProjetDetailleById(id))
                .thenReturn(projetDetaille);

        ProjetDetaille result =
                projetDetailleController.getProjetDetailleById(id);

        assertNotNull(result);
        verify(projetDetailleService).getProjetDetailleById(id);
    }

    @Test
    void testGetAllProjetsDetailles() {
        List<ProjetDetaille> projets = List.of(
                new ProjetDetaille(),
                new ProjetDetaille()
        );

        when(projetDetailleService.getAllProjetsDetailles())
                .thenReturn(projets);

        List<ProjetDetaille> result =
                projetDetailleController.getAllProjetsDetailles();

        assertEquals(2, result.size());
        verify(projetDetailleService).getAllProjetsDetailles();
    }

    @Test
    void testGetProjetDetaillesByProjet() {
        Long projetId = 1L;
        List<ProjetDetaille> projets = List.of(new ProjetDetaille());

        when(projetDetailleService.getProjetDetaillesByProjet(projetId))
                .thenReturn(projets);

        List<ProjetDetaille> result =
                projetDetailleController.getProjetDetaillesByProjet(projetId);

        assertEquals(1, result.size());
        verify(projetDetailleService).getProjetDetaillesByProjet(projetId);
    }

    @Test
    void testAssignProjetDetailleToProjet() {
        Long projetDetailleId = 1L;
        Long projetId = 2L;
        ProjetDetaille projetDetaille = new ProjetDetaille();

        when(projetDetailleService.assignProjetDetailleToProjet(
                projetDetailleId, projetId))
                .thenReturn(projetDetaille);

        ProjetDetaille result =
                projetDetailleController.assignProjetDetailleToProjet(
                        projetDetailleId, projetId);

        assertNotNull(result);
        verify(projetDetailleService).assignProjetDetailleToProjet(
                projetDetailleId, projetId);
    }
}
