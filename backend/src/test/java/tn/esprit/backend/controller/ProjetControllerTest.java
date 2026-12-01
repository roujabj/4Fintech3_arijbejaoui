
package tn.esprit.backend.controller;

import org.junit.jupiter.api.BeforeEach;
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

    private Projet projet;

    @BeforeEach
    void setUp() {
        projet = new Projet();
    }

    @Test
    void testAddProjet() {
        when(projetService.addProjet(projet))
                .thenReturn(projet);

        Projet result = projetController.addProjet(projet);

        assertSame(projet, result);
        verify(projetService).addProjet(projet);
    }

    @Test
    void testUpdateProjet() {
        when(projetService.updateProjet(projet))
                .thenReturn(projet);

        Projet result = projetController.updateProjet(projet);

        assertSame(projet, result);
        verify(projetService).updateProjet(projet);
    }

    @Test
    void testDeleteProjet() {
        projetController.deleteProjet(1L);

        verify(projetService).deleteProjet(1L);
    }

    @Test
    void testGetProjetById() {
        when(projetService.getProjetById(1L))
                .thenReturn(projet);

        Projet result = projetController.getProjetById(1L);

        assertSame(projet, result);
        verify(projetService).getProjetById(1L);
    }

    @Test
    void testGetProjetByIdNotFound() {
        when(projetService.getProjetById(99L))
                .thenReturn(null);

        Projet result = projetController.getProjetById(99L);

        assertNull(result);
        verify(projetService).getProjetById(99L);
    }

    @Test
    void testGetAllProjets() {
        when(projetService.getAllProjets())
                .thenReturn(List.of(projet));

        List<Projet> result = projetController.getAllProjets();

        assertEquals(1, result.size());
        assertSame(projet, result.get(0));
        verify(projetService).getAllProjets();
    }
}
