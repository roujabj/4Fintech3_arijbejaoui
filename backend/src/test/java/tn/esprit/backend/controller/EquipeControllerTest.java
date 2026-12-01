
package tn.esprit.backend.controller;

import org.junit.jupiter.api.BeforeEach;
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

    private Equipe equipe;

    @BeforeEach
    void setUp() {
        equipe = new Equipe();
    }

    @Test
    void testAddEquipe() {
        when(equipeService.addEquipe(equipe))
                .thenReturn(equipe);

        Equipe result = equipeController.addEquipe(equipe);

        assertSame(equipe, result);
        verify(equipeService).addEquipe(equipe);
    }

    @Test
    void testUpdateEquipe() {
        when(equipeService.updateEquipe(equipe))
                .thenReturn(equipe);

        Equipe result = equipeController.updateEquipe(equipe);

        assertSame(equipe, result);
        verify(equipeService).updateEquipe(equipe);
    }

    @Test
    void testDeleteEquipe() {
        equipeController.deleteEquipe(1L);

        verify(equipeService).deleteEquipe(1L);
    }

    @Test
    void testGetEquipeById() {
        when(equipeService.getEquipeById(1L))
                .thenReturn(equipe);

        Equipe result = equipeController.getEquipeById(1L);

        assertSame(equipe, result);
        verify(equipeService).getEquipeById(1L);
    }

    @Test
    void testGetEquipeByIdNotFound() {
        Equipe result = equipeController.getEquipeById(99L);

        assertNull(result);
        verify(equipeService).getEquipeById(99L);
    }

    @Test
    void testGetAllEquipes() {
        when(equipeService.getAllEquipes())
                .thenReturn(List.of(equipe));

        List<Equipe> result = equipeController.getAllEquipes();

        assertEquals(1, result.size());
        assertSame(equipe, result.get(0));
        verify(equipeService).getAllEquipes();
    }

    @Test
    void testGetEquipesByEntreprise() {
        when(equipeService.getEquipesByEntreprise(2L))
                .thenReturn(List.of(equipe));

        List<Equipe> result =
                equipeController.getEquipesByEntreprise(2L);

        assertEquals(1, result.size());
        assertSame(equipe, result.get(0));
        verify(equipeService).getEquipesByEntreprise(2L);
    }

    @Test
    void testAssignEquipeToEntreprise() {
        when(equipeService.assignEquipeToEntreprise(1L, 2L))
                .thenReturn(equipe);

        Equipe result =
                equipeController.assignEquipeToEntreprise(1L, 2L);

        assertSame(equipe, result);
        verify(equipeService)
                .assignEquipeToEntreprise(1L, 2L);
    }

    @Test
    void testAssignEquipeToProjet() {
        when(equipeService.assignEquipeToProjet(1L, 3L))
                .thenReturn(equipe);

        Equipe result =
                equipeController.assignEquipeToProjet(1L, 3L);

        assertSame(equipe, result);
        verify(equipeService)
                .assignEquipeToProjet(1L, 3L);
    }
}
