package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.repository.ProjetDetailleRepository;
import tn.esprit.backend.repository.ProjetRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetDetailleServiceImplTest {

    @Mock
    private ProjetDetailleRepository projetDetailleRepository;

    @Mock
    private ProjetRepository projetRepository;

    @InjectMocks
    private ProjetDetailleServiceImpl projetDetailleService;

    @Test
    void testAddProjetDetaille() {
        ProjetDetaille detail = mock(ProjetDetaille.class);
        when(projetDetailleRepository.save(detail)).thenReturn(detail);

        ProjetDetaille result =
                projetDetailleService.addProjetDetaille(detail);

        assertSame(detail, result);
        verify(projetDetailleRepository).save(detail);
    }

    @Test
    void testUpdateProjetDetaille() {
        ProjetDetaille detail = mock(ProjetDetaille.class);
        when(projetDetailleRepository.save(detail)).thenReturn(detail);

        ProjetDetaille result =
                projetDetailleService.updateProjetDetaille(detail);

        assertSame(detail, result);
        verify(projetDetailleRepository).save(detail);
    }

    @Test
    void testDeleteProjetDetaille() {
        Long id = 1L;

        projetDetailleService.deleteProjetDetaille(id);

        verify(projetDetailleRepository).deleteById(id);
    }

    @Test
    void testGetProjetDetailleByIdFound() {
        Long id = 1L;
        ProjetDetaille detail = mock(ProjetDetaille.class);

        when(projetDetailleRepository.findById(id))
                .thenReturn(Optional.of(detail));

        ProjetDetaille result =
                projetDetailleService.getProjetDetailleById(id);

        assertSame(detail, result);
        verify(projetDetailleRepository).findById(id);
    }

    @Test
    void testGetProjetDetailleByIdNotFound() {
        Long id = 99L;

        when(projetDetailleRepository.findById(id))
                .thenReturn(Optional.empty());

        ProjetDetaille result =
                projetDetailleService.getProjetDetailleById(id);

        assertNull(result);
        verify(projetDetailleRepository).findById(id);
    }

    @Test
    void testGetAllProjetsDetailles() {
        List<ProjetDetaille> details = List.of(
                mock(ProjetDetaille.class),
                mock(ProjetDetaille.class)
        );

        when(projetDetailleRepository.findAll()).thenReturn(details);

        List<ProjetDetaille> result =
                projetDetailleService.getAllProjetsDetailles();

        assertSame(details, result);
        assertEquals(2, result.size());
        verify(projetDetailleRepository).findAll();
    }

    @Test
    void testGetProjetDetaillesByProjet() {
        Long projetId = 1L;
        List<ProjetDetaille> details =
                List.of(mock(ProjetDetaille.class));

        when(projetDetailleRepository.findByProjetId(projetId))
                .thenReturn(details);

        List<ProjetDetaille> result =
                projetDetailleService.getProjetDetaillesByProjet(projetId);

        assertSame(details, result);
        verify(projetDetailleRepository).findByProjetId(projetId);
    }

    @Test
    void testAssignProjetDetailleToProjet() {
        Long detailId = 1L;
        Long projetId = 2L;

        ProjetDetaille detail = mock(ProjetDetaille.class);
        Projet projet = mock(Projet.class);

        when(projetDetailleRepository.findById(detailId))
                .thenReturn(Optional.of(detail));
        when(projetRepository.findById(projetId))
                .thenReturn(Optional.of(projet));
        when(projetDetailleRepository.save(detail)).thenReturn(detail);

        ProjetDetaille result =
                projetDetailleService.assignProjetDetailleToProjet(
                        detailId, projetId
                );

        verify(detail).setProjet(projet);
        verify(projetDetailleRepository).save(detail);
        assertSame(detail, result);
    }
}
