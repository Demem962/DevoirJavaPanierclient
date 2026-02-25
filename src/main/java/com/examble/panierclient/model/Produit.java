package com.examble.panierclient.model;


import java.time.LocalDate;

public class Produit {
    private int idproduit;
    private String libelle;
    private int quantite;
    private double prixunitaire;
    private LocalDate dateperemption;

    public Produit() {

    }

    public Produit(int idproduit, String libelle, int quantite, double prixunitaire, LocalDate dateperemption) {
        this.idproduit = idproduit;
        this.libelle = libelle;
        this.quantite = quantite;
        this.prixunitaire = prixunitaire;
        this.dateperemption = dateperemption;
    }

    public int getIdproduit() {
        return idproduit;
    }

    public void setIdproduit(int idproduit) {
        this.idproduit = idproduit;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public int getQuantite() {
        return quantite;
    }

    public void setQuantite(int quantite) {
        this.quantite = quantite;
    }

    public double getPrixunitaire() {
        return prixunitaire;
    }

    public void setPrixunitaire(double prixunitaire) {
        this.prixunitaire = prixunitaire;
    }

    public LocalDate getDateperemption() {
        return dateperemption;
    }

    public void setDateperemption(LocalDate dateperemption) {
        this.dateperemption = dateperemption;
    }
}
