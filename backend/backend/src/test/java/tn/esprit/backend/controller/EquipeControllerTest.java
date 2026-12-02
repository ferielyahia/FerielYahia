package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.service.IEquipeService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EquipeControllerTest {

    @Mock
    private IEquipeService equipeService;

    @InjectMocks
    private EquipeController equipeController;

    @Test
    void testAddEquipe() {
        Equipe equipe = mock(Equipe.class);
        when(equipeService.addEquipe(equipe)).thenReturn(equipe);

        Equipe result = equipeController.addEquipe(equipe);

        assertSame(equipe, result);
        verify(equipeService).addEquipe(equipe);
    }

    @Test
    void testUpdateEquipe() {
        Equipe equipe = mock(Equipe.class);
        when(equipeService.updateEquipe(equipe)).thenReturn(equipe);

        Equipe result = equipeController.updateEquipe(equipe);

        assertSame(equipe, result);
        verify(equipeService).updateEquipe(equipe);
    }

    @Test
    void testDeleteEquipe() {
        Long id = 1L;

        equipeController.deleteEquipe(id);

        verify(equipeService).deleteEquipe(id);
    }

    @Test
    void testGetEquipeById() {
        Long id = 1L;
        Equipe equipe = mock(Equipe.class);

        when(equipeService.getEquipeById(id)).thenReturn(equipe);

        Equipe result = equipeController.getEquipeById(id);

        assertSame(equipe, result);
        verify(equipeService).getEquipeById(id);
    }

    @Test
    void testGetAllEquipes() {
        List<Equipe> equipes = List.of(
                mock(Equipe.class),
                mock(Equipe.class)
        );

        when(equipeService.getAllEquipes()).thenReturn(equipes);

        List<Equipe> result = equipeController.getAllEquipes();

        assertSame(equipes, result);
        assertEquals(2, result.size());
        verify(equipeService).getAllEquipes();
    }

    @Test
    void testGetEquipesByEntreprise() {
        Long entrepriseId = 1L;
        List<Equipe> equipes = List.of(mock(Equipe.class));

        when(equipeService.getEquipesByEntreprise(entrepriseId))
                .thenReturn(equipes);

        List<Equipe> result =
                equipeController.getEquipesByEntreprise(entrepriseId);

        assertSame(equipes, result);
        verify(equipeService).getEquipesByEntreprise(entrepriseId);
    }

    @Test
    void testAssignEquipeToEntreprise() {
        Long equipeId = 1L;
        Long entrepriseId = 2L;
        Equipe equipe = mock(Equipe.class);

        when(equipeService.assignEquipeToEntreprise(equipeId, entrepriseId))
                .thenReturn(equipe);

        Equipe result = equipeController.assignEquipeToEntreprise(
                equipeId, entrepriseId
        );

        assertSame(equipe, result);
        verify(equipeService).assignEquipeToEntreprise(equipeId, entrepriseId);
    }

    @Test
    void testAssignEquipeToProjet() {
        Long equipeId = 1L;
        Long projetId = 2L;
        Equipe equipe = mock(Equipe.class);

        when(equipeService.assignEquipeToProjet(equipeId, projetId))
                .thenReturn(equipe);

        Equipe result = equipeController.assignEquipeToProjet(
                equipeId, projetId
        );

        assertSame(equipe, result);
        verify(equipeService).assignEquipeToProjet(equipeId, projetId);
    }
}
