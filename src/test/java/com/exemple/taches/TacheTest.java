package com.exemple.taches;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TacheTest {

    @Test
    void uneNouvelleTacheNEstPasFaite() {
        Tache tache = new Tache("Apprendre Git");

        assertFalse(tache.isFaite());
    }

    @Test
    void basculerTermineLaTache() {
        Tache tache = new Tache("Apprendre Git");

        tache.basculer();

        assertTrue(tache.isFaite());
    }

    @Test
    void basculerDeuxFoisRouvreLaTache() {
        Tache tache = new Tache("Apprendre Git");

        tache.basculer();
        tache.basculer();

        assertFalse(tache.isFaite());
    }
}
