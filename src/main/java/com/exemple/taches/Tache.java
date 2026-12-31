package com.exemple.taches;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Tache {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 200)
    private String titre;

    @Column(nullable = false)
    private boolean faite;

    protected Tache() {
        // constructeur requis par JPA
    }

    public Tache(String titre) {
        this.titre = titre;
    }

    public void basculer() {
        this.faite = !this.faite;
    }

    public Long getId() {
        return id;
    }

    public String getTitre() {
        return titre;
    }

    public boolean isFaite() {
        return faite;
    }
}
