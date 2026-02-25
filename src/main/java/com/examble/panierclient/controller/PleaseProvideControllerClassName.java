package com.examble.panierclient.controller;

import com.examble.panierclient.dao.PanierDAO;
import com.examble.panierclient.dao.ProduitDAO;
import com.examble.panierclient.model.Panier;
import com.examble.panierclient.model.Produit;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.net.URL;
import java.sql.SQLException;
import java.util.Date;
import java.util.List;
import java.util.ResourceBundle;

public class PleaseProvideControllerClassName implements Initializable {
    PanierDAO daopp = new PanierDAO();
    ProduitDAO daopo = new ProduitDAO();

    @FXML
    private Button btnAjouter;

    @FXML
    private Button btnAjouterp;

    @FXML
    private Button btnModifierp;

    @FXML
    private Button btnSupprimerp;

    @FXML
    private TableColumn<Panier, Date> columnDateCration;

    @FXML
    private TableColumn<Produit, Date> columnDatePerenption;

    @FXML
    private TableColumn<Produit, Integer> columnIdProduit;

    @FXML
    private TableColumn<Produit, String> columnLibelle;

    @FXML
    private TableColumn<Panier, String> columnNomComplet;

    @FXML
    private TableColumn<Produit, Double> columnPrixUnitaire;

    @FXML
    private TableColumn<Produit, Integer> columnQuantiter;

    @FXML
    private TableColumn<Panier, Integer> columnid;

    @FXML
    private DatePicker dateDateCreation;

    @FXML
    private DatePicker dateDatePerenption;

    @FXML
    private TableView<Panier> tablePanier;
    @FXML
    private TableView<Produit> tableProduit;

    @FXML
    private TextField txtLibelle;

    @FXML
    private TextField txtNomComplet;

    @FXML
    private TextField txtPrixUnitaire;

    @FXML
    private TextField txtQuantiter;


    @FXML
    protected void ajouterPanier() throws SQLException {
        Panier pa = new Panier();

        pa.setNomcomplet(txtNomComplet.getText());
        pa.setDatecreation(dateDateCreation.getValue());

        daopp.Ajout(pa);
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Enregistrement");
        alert.setContentText("Panier ajouter");
        alert.showAndWait();
        this.load();

    }
    private void load() throws SQLException {
        List<Panier> liste_pa = daopp.Lister();
        ObservableList<Panier> list = FXCollections.observableArrayList();

        for(Panier pa:liste_pa){
            list.add(pa);
        }
        tablePanier.setItems(list);
    }

    @FXML
    protected void ajouterProduit() throws SQLException {

        if (dateDatePerenption.getValue() == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Erreur");
            alert.setContentText("Veuillez choisir une date de péremption !");
            alert.showAndWait();
            return;
        }

        Produit pr = new Produit();

        pr.setLibelle(txtLibelle.getText());
        pr.setQuantite(Integer.parseInt(txtQuantiter.getText()));
        pr.setPrixunitaire(Double.parseDouble(txtPrixUnitaire.getText()));
        pr.setDateperemption(dateDatePerenption.getValue());

        daopo.Ajout(pr);

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Enregistrement");
        alert.setContentText("Produit ajouté");
        alert.showAndWait();
        this.load1();
    }

    private void load1() throws SQLException {
        List<Produit> list_p = daopo.Lister();
        ObservableList<Produit> list = FXCollections.observableArrayList();

        for(Produit p:list_p){
            list.add(p);
        }
        tableProduit.setItems(list);
    }

    @FXML
    protected void supprimerProduitp() throws SQLException {
        Produit p = tableProduit.getSelectionModel().getSelectedItem();

        if(p != null) {
            daopo.Supprimer(p);

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Suppression");
            alert.setContentText("Produit supprimer");
            alert.showAndWait();
            this.load1();
        } else {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Suppression");
            alert.setContentText("Veuillez sélectionner une produit dabord");
            alert.showAndWait();
        }
    }

    @FXML
    protected void modifierProduitp() throws SQLException{
        Produit p = tableProduit.getSelectionModel().getSelectedItem();

        if(p == null) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Modification");
            alert.setContentText("Veuillez sélectionner un produit");
            alert.showAndWait();
            return;
        }

        p.setLibelle(txtLibelle.getText());
        p.setQuantite(Integer.parseInt(txtQuantiter.getText()));
        p.setPrixunitaire(Double.parseDouble(txtPrixUnitaire.getText()));
        p.setDateperemption(dateDatePerenption.getValue());

        daopo.Modifier(p);

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Modification");
        alert.setContentText("Produit modifié");
        alert.showAndWait();
        this.load1();
    }
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        columnid.setCellValueFactory(new PropertyValueFactory<>("id"));
        columnNomComplet.setCellValueFactory(new PropertyValueFactory<>("nomcomplet"));
        columnDateCration.setCellValueFactory(new PropertyValueFactory<>("datecreation"));

        columnIdProduit.setCellValueFactory(new PropertyValueFactory<>("idproduit"));
        columnLibelle.setCellValueFactory(new PropertyValueFactory<>("libelle"));
        columnQuantiter.setCellValueFactory(new PropertyValueFactory<>("quantite"));
        columnPrixUnitaire.setCellValueFactory(new PropertyValueFactory<>("prixunitaire"));
        columnDatePerenption.setCellValueFactory(new PropertyValueFactory<>("dateperemption"));

    }
}