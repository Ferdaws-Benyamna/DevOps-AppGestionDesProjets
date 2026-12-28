package tn.esprit.backend;

import org.junit.jupiter.api.Test;
import tn.esprit.backend.entity.*;
import tn.esprit.backend.repository.*;
import tn.esprit.backend.service.impl.*;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.*;

class ServicesTest {

    EntrepriseRepository entreprises = mock(EntrepriseRepository.class);
    EquipeRepository equipes = mock(EquipeRepository.class);
    ProjetRepository projets = mock(ProjetRepository.class);
    ProjetDetailleRepository details = mock(ProjetDetailleRepository.class);

    @Test
    void entrepriseService() {
        var service = new EntrepriseServiceImpl(entreprises);
        var e = new Entreprise();
        when(entreprises.save(e)).thenReturn(e);
        when(entreprises.findById(1L)).thenReturn(Optional.of(e));
        assertSame(e, service.addEntreprise(e));
        assertSame(e, service.updateEntreprise(e));
        assertSame(e, service.getEntrepriseById(1L));
        service.getAllEntreprises();
        service.deleteEntreprise(1L);
        verify(entreprises).deleteById(1L);
    }

    @Test
    void projetService() {
        var service = new ProjetServiceImpl(projets);
        var p = new Projet();
        when(projets.save(p)).thenReturn(p);
        when(projets.findById(1L)).thenReturn(Optional.of(p));
        assertSame(p, service.addProjet(p));
        assertSame(p, service.updateProjet(p));
        assertSame(p, service.getProjetById(1L));
        service.getAllProjets();
        service.deleteProjet(1L);
        verify(projets).deleteById(1L);
    }

    @Test
    void equipeService() {
        var service = new EquipeServiceImpl(equipes, entreprises, projets);
        var eq = new Equipe();
        when(equipes.save(eq)).thenReturn(eq);
        when(equipes.findById(1L)).thenReturn(Optional.of(eq));
        when(entreprises.findById(1L)).thenReturn(Optional.of(new Entreprise()));
        when(projets.findById(1L)).thenReturn(Optional.of(new Projet()));
        assertSame(eq, service.addEquipe(eq));
        assertSame(eq, service.updateEquipe(eq));
        assertSame(eq, service.getEquipeById(1L));
        assertSame(eq, service.assignEquipeToEntreprise(1L, 1L));
        assertSame(eq, service.assignEquipeToProjet(1L, 1L));
        service.getAllEquipes();
        service.getEquipesByEntreprise(1L);
        service.deleteEquipe(1L);
        verify(equipes).deleteById(1L);
    }

    @Test
    void projetDetailleService() {
        var service = new ProjetDetailleServiceImpl(details, projets);
        var d = new ProjetDetaille();
        when(details.save(d)).thenReturn(d);
        when(details.findById(1L)).thenReturn(Optional.of(d));
        when(projets.findById(1L)).thenReturn(Optional.of(new Projet()));
        assertSame(d, service.addProjetDetaille(d));
        assertSame(d, service.updateProjetDetaille(d));
        assertSame(d, service.getProjetDetailleById(1L));
        assertSame(d, service.assignProjetDetailleToProjet(1L, 1L));
        service.getAllProjetsDetailles();
        service.getProjetDetaillesByProjet(1L);
        service.deleteProjetDetaille(1L);
        verify(details).deleteById(1L);
    }
}
