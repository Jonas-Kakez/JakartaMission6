/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.indonesia.udbl.jakartamissionudbl.beans;

import com.indonesia.udbl.jakartamissionudbl.business.LieuEntrepriseBean;
import com.indonesia.udbl.jakartamissionudbl.entities.Lieu;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.List;

/**
 *
 * @author jeank
 */
@Named("lieuBean")
@RequestScoped
public class LieuBean implements Serializable {

    private String nom;
    private String description;
    private double longitude;
    private double latitude;

    @Inject
    private LieuEntrepriseBean lieuEntrepriseBean;

    // Getters & Setters
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public double getLongitude() { return longitude; }
    public void setLongitude(double longitude) { this.longitude = longitude; }

    public double getLatitude() { return latitude; }
    public void setLatitude(double latitude) { this.latitude = latitude; }

    // Retourne tous les lieux
    public List<Lieu> getLieux() {
        return lieuEntrepriseBean.listerTousLesLieux();
    }

    // Méthode appelée depuis le formulaire JSF
    public String enregistrer() {
        if (nom != null && !nom.isEmpty() && description != null && !description.isEmpty()) {
            lieuEntrepriseBean.ajouterLieuEntreprise(nom, description, latitude, longitude);
            // Réinitialiser les champs après enregistrement
            nom = "";
            description = "";
            latitude = 0;
            longitude = 0;
        }
        return null; // reste sur la même page
    }
}
