package com.examble.panierclient.model;


import javafx.scene.control.Tooltip;

import java.time.LocalDate;

public class Panier {
    private int id;
    private String nomcomplet;
    private LocalDate datecreation;

    public Panier() {}

    public Panier(int id, String nomcomplet, LocalDate datecreation) {
        this.id = id;
        this.nomcomplet = nomcomplet;
        this.datecreation = datecreation;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNomcomplet() {
        return nomcomplet;
    }

    public void setNomcomplet(String nomcomplet) {
        this.nomcomplet = nomcomplet;
    }

    public LocalDate getDatecreation() {
        return datecreation;
    }

    public void setDatecreation(LocalDate datecreation) {
        this.datecreation = datecreation;
    }

}
