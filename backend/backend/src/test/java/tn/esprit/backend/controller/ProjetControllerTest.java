package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.service.IProjetService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetControllerTest {

    @Mock
    private IProjetService projetService;

    @InjectMocks
    private ProjetController projetController;

    @Test
    void testAddProjet() {
        Projet projet = mock(Projet.class);
        when(projetService.addProjet(projet)).thenReturn(projet);

        Projet result = projetController.addProjet(projet);

        assertSame(projet, result);
        verify(projetService).addProjet(projet);
    }

    @Test
    void testUpdateProjet() {
        Projet projet = mock(Projet.class);
        when(projetService.updateProjet(projet)).thenReturn(projet);

        Projet result = projetController.updateProjet(projet);

        assertSame(projet, result);
        verify(projetService).updateProjet(projet);
    }

    @Test
    void testDeleteProjet() {
        Long id = 1L;

        projetController.deleteProjet(id);

        verify(projetService).deleteProjet(id);
    }

    @Test
    void testGetProjetById() {
        Long id = 1L;
        Projet projet = mock(Projet.class);

        when(projetService.getProjetById(id)).thenReturn(projet);

        Projet result = projetController.getProjetById(id);

        assertSame(projet, result);
        verify(projetService).getProjetById(id);
    }

    @Test
    void testGetAllProjets() {
        List<Projet> projets = List.of(
                mock(Projet.class),
                mock(Projet.class)
        );

        when(projetService.getAllProjets()).thenReturn(projets);

        List<Projet> result = projetController.getAllProjets();

        assertSame(projets, result);
        assertEquals(2, result.size());
        verify(projetService).getAllProjets();
    }
}
