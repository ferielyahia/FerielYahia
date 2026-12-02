package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.ProjetRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetServiceImplTest {

    @Mock
    private ProjetRepository projetRepository;

    @InjectMocks
    private ProjetServiceImpl projetService;

    @Test
    void testAddProjet() {
        Projet projet = mock(Projet.class);
        when(projetRepository.save(projet)).thenReturn(projet);

        Projet result = projetService.addProjet(projet);

        assertNotNull(result);
        assertSame(projet, result);
        verify(projetRepository).save(projet);
    }

    @Test
    void testUpdateProjet() {
        Projet projet = mock(Projet.class);
        when(projetRepository.save(projet)).thenReturn(projet);

        Projet result = projetService.updateProjet(projet);

        assertSame(projet, result);
        verify(projetRepository).save(projet);
    }

    @Test
    void testDeleteProjet() {
        Long id = 1L;

        projetService.deleteProjet(id);

        verify(projetRepository).deleteById(id);
    }

    @Test
    void testGetProjetByIdFound() {
        Long id = 1L;
        Projet projet = mock(Projet.class);

        when(projetRepository.findById(id))
                .thenReturn(Optional.of(projet));

        Projet result = projetService.getProjetById(id);

        assertSame(projet, result);
        verify(projetRepository).findById(id);
    }

    @Test
    void testGetProjetByIdNotFound() {
        Long id = 99L;

        when(projetRepository.findById(id))
                .thenReturn(Optional.empty());

        Projet result = projetService.getProjetById(id);

        assertNull(result);
        verify(projetRepository).findById(id);
    }

    @Test
    void testGetAllProjets() {
        List<Projet> projets = List.of(
                mock(Projet.class),
                mock(Projet.class)
        );

        when(projetRepository.findAll()).thenReturn(projets);

        List<Projet> result = projetService.getAllProjets();

        assertEquals(2, result.size());
        assertSame(projets, result);
        verify(projetRepository).findAll();
    }
}
