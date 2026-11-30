
package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.BeforeEach;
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

    private Projet projet;

    @BeforeEach
    void setUp() {
        projet = new Projet();
    }

    @Test
    void testAddProjet() {
        when(projetRepository.save(projet))
                .thenReturn(projet);

        Projet result = projetService.addProjet(projet);

        assertSame(projet, result);
        verify(projetRepository).save(projet);
    }

    @Test
    void testUpdateProjet() {
        when(projetRepository.save(projet))
                .thenReturn(projet);

        Projet result = projetService.updateProjet(projet);

        assertSame(projet, result);
        verify(projetRepository).save(projet);
    }

    @Test
    void testDeleteProjet() {
        projetService.deleteProjet(1L);

        verify(projetRepository).deleteById(1L);
    }

    @Test
    void testGetProjetById() {
        when(projetRepository.findById(1L))
                .thenReturn(Optional.of(projet));

        Projet result = projetService.getProjetById(1L);

        assertSame(projet, result);
        verify(projetRepository).findById(1L);
    }

    @Test
    void testGetProjetByIdNotFound() {
        when(projetRepository.findById(99L))
                .thenReturn(Optional.empty());

        Projet result = projetService.getProjetById(99L);

        assertNull(result);
        verify(projetRepository).findById(99L);
    }

    @Test
    void testGetAllProjets() {
        when(projetRepository.findAll())
                .thenReturn(List.of(projet));

        List<Projet> result = projetService.getAllProjets();

        assertEquals(1, result.size());
        assertSame(projet, result.get(0));
        verify(projetRepository).findAll();
    }
}
