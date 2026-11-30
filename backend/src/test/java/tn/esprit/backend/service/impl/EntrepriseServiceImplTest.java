
package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.repository.EntrepriseRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EntrepriseServiceImplTest {

    @Mock
    private EntrepriseRepository entrepriseRepository;

    @InjectMocks
    private EntrepriseServiceImpl entrepriseService;

    private Entreprise entreprise;

    @BeforeEach
    void setUp() {
        entreprise = new Entreprise();
    }

    @Test
    void testAddEntreprise() {
        when(entrepriseRepository.save(entreprise))
                .thenReturn(entreprise);

        Entreprise result =
                entrepriseService.addEntreprise(entreprise);

        assertSame(entreprise, result);
        verify(entrepriseRepository).save(entreprise);
    }

    @Test
    void testUpdateEntreprise() {
        when(entrepriseRepository.save(entreprise))
                .thenReturn(entreprise);

        Entreprise result =
                entrepriseService.updateEntreprise(entreprise);

        assertSame(entreprise, result);
        verify(entrepriseRepository).save(entreprise);
    }

    @Test
    void testDeleteEntreprise() {
        entrepriseService.deleteEntreprise(1L);

        verify(entrepriseRepository).deleteById(1L);
    }

    @Test
    void testGetEntrepriseById() {
        when(entrepriseRepository.findById(1L))
                .thenReturn(Optional.of(entreprise));

        Entreprise result =
                entrepriseService.getEntrepriseById(1L);

        assertSame(entreprise, result);
        verify(entrepriseRepository).findById(1L);
    }

    @Test
    void testGetAllEntreprises() {
        when(entrepriseRepository.findAll())
                .thenReturn(List.of(entreprise));

        List<Entreprise> result =
                entrepriseService.getAllEntreprises();

        assertEquals(1, result.size());
        assertSame(entreprise, result.get(0));
        verify(entrepriseRepository).findAll();
    }
}
