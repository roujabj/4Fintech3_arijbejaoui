
package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.EntrepriseRepository;
import tn.esprit.backend.repository.EquipeRepository;
import tn.esprit.backend.repository.ProjetRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EquipeServiceImplTest {

    @Mock
    private EquipeRepository equipeRepository;

    @Mock
    private EntrepriseRepository entrepriseRepository;

    @Mock
    private ProjetRepository projetRepository;

    @InjectMocks
    private EquipeServiceImpl equipeService;

    private Equipe equipe;

    @BeforeEach
    void setUp() {
        equipe = new Equipe();
    }

    @Test
    void testAddEquipe() {
        when(equipeRepository.save(equipe)).thenReturn(equipe);

        assertSame(equipe, equipeService.addEquipe(equipe));
        verify(equipeRepository).save(equipe);
    }

    @Test
    void testUpdateEquipe() {
        when(equipeRepository.save(equipe)).thenReturn(equipe);

        assertSame(equipe, equipeService.updateEquipe(equipe));
        verify(equipeRepository).save(equipe);
    }

    @Test
    void testDeleteEquipe() {
        equipeService.deleteEquipe(1L);

        verify(equipeRepository).deleteById(1L);
    }

    @Test
    void testGetEquipeById() {
        when(equipeRepository.findById(1L))
                .thenReturn(Optional.of(equipe));

        assertSame(equipe, equipeService.getEquipeById(1L));
    }

    @Test
    void testGetAllEquipes() {
        when(equipeRepository.findAll())
                .thenReturn(List.of(equipe));

        assertEquals(1, equipeService.getAllEquipes().size());
    }

    @Test
    void testGetEquipesByEntreprise() {
        when(equipeRepository.findByEntrepriseId(1L))
                .thenReturn(List.of(equipe));

        assertEquals(1,
                equipeService.getEquipesByEntreprise(1L).size());
    }

    @Test
    void testAssignEquipeToEntreprise() {
        Entreprise entreprise = new Entreprise();

        when(equipeRepository.findById(1L))
                .thenReturn(Optional.of(equipe));
        when(entrepriseRepository.findById(2L))
                .thenReturn(Optional.of(entreprise));
        when(equipeRepository.save(equipe))
                .thenReturn(equipe);

        Equipe result =
                equipeService.assignEquipeToEntreprise(1L, 2L);

        assertSame(entreprise, result.getEntreprise());
        verify(equipeRepository).save(equipe);
    }

    @Test
    void testAssignEquipeToProjet() {
        Projet projet = new Projet();
        equipe.setProjets(new ArrayList<>());

        when(equipeRepository.findById(1L))
                .thenReturn(Optional.of(equipe));
        when(projetRepository.findById(2L))
                .thenReturn(Optional.of(projet));
        when(equipeRepository.save(equipe))
                .thenReturn(equipe);

        Equipe result =
                equipeService.assignEquipeToProjet(1L, 2L);

        assertTrue(result.getProjets().contains(projet));
        verify(equipeRepository).save(equipe);
    }
}
