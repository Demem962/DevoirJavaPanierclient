package com.examble.panierclient.model;

public class LignePanier {
    private int id;
    private int idpanier;
    private int idproduit;
    private int quantite;

    public LignePanier() {}

    public LignePanier(int id, int idpanier, int idproduit, int quantite) {
        this.id = id;
        this.idpanier = idpanier;
        this.idproduit = idproduit;
        this.quantite = quantite;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdpanier() {
        return idpanier;
    }

    public void setIdpanier(int idpanier) {
        this.idpanier = idpanier;
    }

    public int getIdproduit() {
        return idproduit;
    }

    public void setIdproduit(int idproduit) {
        this.idproduit = idproduit;
    }

    public int getQuantite() {
        return quantite;
    }

    public void setQuantite(int quantite) {
        this.quantite = quantite;
    }
}
