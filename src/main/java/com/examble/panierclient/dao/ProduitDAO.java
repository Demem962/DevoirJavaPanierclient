package com.examble.panierclient.dao;

import com.examble.panierclient.model.Produit;

import java.sql.Date;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProduitDAO {

    DB db = new DB();

    public void Ajout(Produit p) throws SQLException {
        db.Getconnection();
        String sql="INSERT INTO Produit (idproduit,libelle,quantite,prixunitaire,dateperemption) VALUES (NULL,?,?,?,?)";
        db.initPrepare(sql);
        db.getPstm().setString(1, p.getLibelle());
        db.getPstm().setInt(2,p.getQuantite());
        db.getPstm().setDouble(3,p.getPrixunitaire());
        db.getPstm().setDate(4,Date.valueOf(p.getDateperemption()));

        db.executeMaj();
    }

    public List<Produit> Lister() throws SQLException {
        List<Produit> liste_p = new ArrayList<>();
        String sql = "SELECT * FROM Produit";
        db.initPrepare(sql);

        ResultSet rs = db.executSelect();

        while(rs.next())
        {
            Produit p = new Produit();
            p.setIdproduit(rs.getInt("idproduit"));
            p.setLibelle(rs.getString("libelle"));
            p.setQuantite(rs.getInt("quantite"));
            p.setPrixunitaire(rs.getDouble("prixunitaire"));
            p.setDateperemption(rs.getDate("dateperemption").toLocalDate());
            liste_p.add(p);
        }
        return liste_p;
    }

    public void Supprimer(Produit p) throws SQLException {
        db.Getconnection();
        String sql="Delete from Produit where idproduit=?";
        db.initPrepare(sql);
        db.getPstm().setInt(1,p.getIdproduit());
        db.executeMaj();
    }

    public void Modifier(Produit p) throws SQLException {
        db.Getconnection();
        String sql = "Update produit set libelle=?,quantite=?,prixunitaire=?,dateperemption=? where idproduit=? ";
        db.initPrepare(sql);
        db.getPstm().setString(1,p.getLibelle());
        db.getPstm().setInt(2,p.getQuantite());
        db.getPstm().setDouble(3,p.getPrixunitaire());
        db.getPstm().setDate(4, Date.valueOf(p.getDateperemption()));
        db.getPstm().setInt(5,p.getIdproduit());
        db.executeMaj();
    }
}

