package com.examble.panierclient.dao;

import com.examble.panierclient.model.Panier;

import java.sql.Date;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PanierDAO {

    DB db = new DB();

    public void Ajout(Panier p) throws SQLException {
        db.Getconnection();

        String sql = "INSERT INTO Panier (id, nomcomplet, datecreation) VALUES (NULL, ?, ?)";
        db.initPrepare(sql);

        db.getPstm().setString(1, p.getNomcomplet());
        db.getPstm().setDate(2, Date.valueOf(p.getDatecreation()));

        db.executeMaj();
    }

    public List<Panier> Lister() throws SQLException {
        List<Panier> liste_pa = new ArrayList<>();

        String sql = "SELECT * FROM Panier";
        db.initPrepare(sql);

        ResultSet rs = db.executSelect();

        while (rs.next()) {
            Panier p = new Panier();
            p.setId(rs.getInt("id"));
            p.setNomcomplet(rs.getString("nomcomplet"));
            p.setDatecreation(rs.getDate("datecreation").toLocalDate());
            liste_pa.add(p);
        }

        return liste_pa;
    }
}