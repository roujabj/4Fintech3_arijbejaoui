
package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.BeforeEach;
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

    private ProjetDetaille projetDetaille;

    @BeforeEach
    void setUp() {
        projetDetaille = new ProjetDetaille();
    }

    @Test
    void testAddProjetDetaille() {
        when(projetDetailleRepository.save(projetDetaille))
                .thenReturn(projetDetaille);

        ProjetDetaille result =
                projetDetailleService.addProjetDetaille(projetDetaille);

        assertSame(projetDetaille, result);
        verify(projetDetailleRepository).save(projetDetaille);
    }

    @Test
    void testUpdateProjetDetaille() {
        when(projetDetailleRepository.save(projetDetaille))
                .thenReturn(projetDetaille);

        ProjetDetaille result =
                projetDetailleService.updateProjetDetaille(projetDetaille);

        assertSame(projetDetaille, result);
        verify(projetDetailleRepository).save(projetDetaille);
    }

    @Test
    void testDeleteProjetDetaille() {
        projetDetailleService.deleteProjetDetaille(1L);

        verify(projetDetailleRepository).deleteById(1L);
    }

    @Test
    void testGetProjetDetailleById() {
        when(projetDetailleRepository.findById(1L))
                .thenReturn(Optional.of(projetDetaille));

        ProjetDetaille result =
                projetDetailleService.getProjetDetailleById(1L);

        assertSame(projetDetaille, result);
    }

    @Test
    void testGetProjetDetailleByIdNotFound() {
        when(projetDetailleRepository.findById(99L))
                .thenReturn(Optional.empty());

        ProjetDetaille result =
                projetDetailleService.getProjetDetailleById(99L);

        assertNull(result);
    }

    @Test
    void testGetAllProjetsDetailles() {
        when(projetDetailleRepository.findAll())
                .thenReturn(List.of(projetDetaille));

        List<ProjetDetaille> result =
                projetDetailleService.getAllProjetsDetailles();

        assertEquals(1, result.size());
        assertSame(projetDetaille, result.get(0));
    }

    @Test
    void testGetProjetDetaillesByProjet() {
        when(projetDetailleRepository.findByProjetId(2L))
                .thenReturn(List.of(projetDetaille));

        List<ProjetDetaille> result =
                projetDetailleService.getProjetDetaillesByProjet(2L);

        assertEquals(1, result.size());
        verify(projetDetailleRepository).findByProjetId(2L);
    }

    @Test
    void testAssignProjetDetailleToProjet() {
        Projet projet = new Projet();

        when(projetDetailleRepository.findById(1L))
                .thenReturn(Optional.of(projetDetaille));

        when(projetRepository.findById(2L))
                .thenReturn(Optional.of(projet));

        when(projetDetailleRepository.save(projetDetaille))
                .thenReturn(projetDetaille);

        ProjetDetaille result =
                projetDetailleService.assignProjetDetailleToProjet(1L, 2L);

        assertSame(projet, result.getProjet());
        verify(projetDetailleRepository).save(projetDetaille);
    }
}
