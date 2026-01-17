package com.indonesia.udbl.jakartamissionudbl.beans;

import com.indonesia.udbl.jakartamissionudbl.business.LieuEntrepriseBean;
import com.indonesia.udbl.jakartamissionudbl.business.VisiteEntrepriseBean;
import com.indonesia.udbl.jakartamissionudbl.entities.Lieu;
import com.indonesia.udbl.jakartamissionudbl.entities.Utilisateur;
import com.indonesia.udbl.jakartamissionudbl.entities.Visite;
import jakarta.ejb.EJB;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.List;

@Named
@ViewScoped
public class VisiteBean implements Serializable {

    private static final long serialVersionUID = 1L;

    private Integer lieuId;           // <-- type corrigé Integer
    private Visite visite;            
    private List<Visite> visites;     
    private List<Lieu> lieux;         
    private Lieu lieuSelectionne;     

    @EJB
    private LieuEntrepriseBean lieuEntrepriseBean;

    @EJB
    private VisiteEntrepriseBean visiteEntrepriseBean;

    // Constructeur
    public VisiteBean() {
        visite = new Visite();
    }

    // ---------------- Initialisation des lieux pour selectOneMenu ----------------
    public List<Lieu> getLieux() {
        if (lieux == null) {
            lieux = lieuEntrepriseBean.listerTous();
        }
        return lieux;
    }

    // ---------------- Récupérer l'utilisateur connecté depuis la session ----------------
    private Utilisateur getUtilisateurConnecte() {
        Object obj = FacesContext.getCurrentInstance()
                .getExternalContext()
                .getSessionMap()
                .get("user"); // "user" doit contenir l'objet Utilisateur
        if (obj instanceof Utilisateur) {
            return (Utilisateur) obj;
        }
        return null;
    }

    // ---------------- Enregistrement d'une visite ----------------
    public String enregistrerVisite() {
        Utilisateur utilisateur = getUtilisateurConnecte();

        if (utilisateur == null) {
            return "login?faces-redirect=true";
        }

        Lieu lieu = lieuEntrepriseBean.find(lieuId);
        if (lieu == null) {
            return null; // ou ajouter message d'erreur
        }

        visite.setLieu(lieu);
        visite.setUtilisateur(utilisateur);
        visiteEntrepriseBean.enregistrer(visite);

        visite = new Visite(); // réinitialiser

        return "resultat?faces-redirect=true";
    }

    // ---------------- Liste toutes les visites ----------------
    public List<Visite> getVisites() {
        if (visites == null) {
            visites = visiteEntrepriseBean.listerToutes();
        }
        return visites;
    }

    // ---------------- Getters et Setters ----------------
    public Integer getLieuId() {
        return lieuId;
    }

    public void setLieuId(Integer lieuId) {
        this.lieuId = lieuId;
    }

    public Visite getVisite() {
        return visite;
    }

    public void setVisite(Visite visite) {
        this.visite = visite;
    }

    public void setVisites(List<Visite> visites) {
        this.visites = visites;
    }

    public Lieu getLieuSelectionne() {
        return lieuSelectionne;
    }

    public void setLieuSelectionne(Lieu lieuSelectionne) {
        this.lieuSelectionne = lieuSelectionne;
    }

    public void setLieux(List<Lieu> lieux) {
        this.lieux = lieux;
    }
}
