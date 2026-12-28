package tn.esprit.backend;

import org.junit.jupiter.api.Test;
import tn.esprit.backend.controller.*;
import tn.esprit.backend.service.*;

import static org.mockito.Mockito.*;

class ControllersTest {

    @Test
    void entrepriseController() {
        var s = mock(IEntrepriseService.class);
        var c = new EntrepriseController(s);
        c.addEntreprise(null);
        c.updateEntreprise(null);
        c.getEntrepriseById(1L);
        c.getAllEntreprises();
        c.deleteEntreprise(1L);
        verify(s).deleteEntreprise(1L);
    }

    @Test
    void projetController() {
        var s = mock(IProjetService.class);
        var c = new ProjetController(s);
        c.addProjet(null);
        c.updateProjet(null);
        c.getProjetById(1L);
        c.getAllProjets();
        c.deleteProjet(1L);
        verify(s).deleteProjet(1L);
    }

    @Test
    void equipeController() {
        var s = mock(IEquipeService.class);
        var c = new EquipeController(s);
        c.addEquipe(null);
        c.updateEquipe(null);
        c.getEquipeById(1L);
        c.getAllEquipes();
        c.getEquipesByEntreprise(1L);
        c.assignEquipeToEntreprise(1L, 1L);
        c.assignEquipeToProjet(1L, 1L);
        c.deleteEquipe(1L);
        verify(s).deleteEquipe(1L);
    }

    @Test
    void projetDetailleController() {
        var s = mock(IProjetDetailleService.class);
        var c = new ProjetDetailleController(s);
        c.addProjetDetaille(null);
        c.updateProjetDetaille(null);
        c.getProjetDetailleById(1L);
        c.getAllProjetsDetailles();
        c.getProjetDetaillesByProjet(1L);
        c.assignProjetDetailleToProjet(1L, 1L);
        c.deleteProjetDetaille(1L);
        verify(s).deleteProjetDetaille(1L);
    }
}
