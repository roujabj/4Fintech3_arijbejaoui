
package tn.esprit.backend.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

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

    private Entreprise entreprise;

    @BeforeEach
    void setUp() {
        entreprise = new Entreprise();
    }

    @Test
    void testAddEntreprise() {
        when(entrepriseService.addEntreprise(entreprise))
                .thenReturn(entreprise);

        Entreprise result =
                entrepriseController.addEntreprise(entreprise);

        assertSame(entreprise, result);
        verify(entrepriseService).addEntreprise(entreprise);
    }

    @Test
    void testUpdateEntreprise() {
        when(entrepriseService.updateEntreprise(entreprise))
                .thenReturn(entreprise);

        Entreprise result =
                entrepriseController.updateEntreprise(entreprise);

        assertSame(entreprise, result);
        verify(entrepriseService).updateEntreprise(entreprise);
    }

    @Test
    void testDeleteEntreprise() {
        entrepriseController.deleteEntreprise(1L);

        verify(entrepriseService).deleteEntreprise(1L);
    }

    @Test
    void testGetEntrepriseById() {
        when(entrepriseService.getEntrepriseById(1L))
                .thenReturn(entreprise);

        Entreprise result =
                entrepriseController.getEntrepriseById(1L);

        assertSame(entreprise, result);
        verify(entrepriseService).getEntrepriseById(1L);
    }

    @Test
    void testGetEntrepriseByIdNotFound() {
        when(entrepriseService.getEntrepriseById(99L))
                .thenReturn(null);

        Entreprise result =
                entrepriseController.getEntrepriseById(99L);

        assertNull(result);
        verify(entrepriseService).getEntrepriseById(99L);
    }

    @Test
    void testGetAllEntreprises() {
        when(entrepriseService.getAllEntreprises())
                .thenReturn(List.of(entreprise));

        List<Entreprise> result =
                entrepriseController.getAllEntreprises();

        assertEquals(1, result.size());
        assertSame(entreprise, result.get(0));
        verify(entrepriseService).getAllEntreprises();
    }
}
