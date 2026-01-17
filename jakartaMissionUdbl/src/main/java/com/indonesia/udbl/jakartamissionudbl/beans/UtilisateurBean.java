package com.indonesia.udbl.jakartamissionudbl.beans;

import com.indonesia.udbl.jakartamissionudbl.business.UtilisateurEntrepriseBean;
import com.indonesia.udbl.jakartamissionudbl.entities.Utilisateur;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.io.Serializable;

@Named("utilisateurBean")
@SessionScoped
public class UtilisateurBean implements Serializable {

    private static final long serialVersionUID = 1L;

    // =========================
    // Injection Bean métier
    // =========================
    @Inject
    private UtilisateurEntrepriseBean utilisateurEntrepriseBean;

    // =========================
    // Utilisateur connecté
    // =========================
    private Utilisateur utilisateur; // 🔹 renommé pour correspondre à a_propos.xhtml

    // =========================
    // Champs modification
    // =========================
    private String description;

    @NotBlank(message = "Ancien mot de passe obligatoire")
    private String ancienMotDePasse;

    @NotBlank(message = "Nouveau mot de passe obligatoire")
    @Size(min = 6, message = "Minimum 6 caractères")
    @Pattern(
        regexp = "^(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&]).{6,}$",
        message = "Le mot de passe doit contenir une majuscule, un chiffre et un caractère spécial"
    )
    private String nouveauMotDePasse;

    @NotBlank(message = "Confirmation obligatoire")
    private String confirmationMotDePasse;

    // =========================
    // Initialisation après login
    // =========================
    public void chargerUtilisateur(Utilisateur utilisateur) {
        this.utilisateur = utilisateur;
        this.description = utilisateur.getDescription();
    }

    // =========================
    // Mise à jour du profil
    // =========================
    public void mettreAJourProfil() {
        FacesContext context = FacesContext.getCurrentInstance();

        try {
            utilisateur.setDescription(description);
            utilisateurEntrepriseBean.mettreAJourUtilisateur(utilisateur);

            context.addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_INFO,
                "Profil mis à jour avec succès", null));

        } catch (Exception e) {
            context.addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_ERROR,
                "Erreur lors de la mise à jour du profil", null));
        }
    }

    // =========================
    // Changement de mot de passe
    // =========================
    public void changerMotDePasse() {
        FacesContext context = FacesContext.getCurrentInstance();

        if (!nouveauMotDePasse.equals(confirmationMotDePasse)) {
            context.addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_ERROR,
                "Les mots de passe ne correspondent pas", null));
            return;
        }

        try {
            utilisateurEntrepriseBean.changerMotDePasse(utilisateur, nouveauMotDePasse);

            context.addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_INFO,
                "Mot de passe modifié avec succès", null));

            ancienMotDePasse = "";
            nouveauMotDePasse = "";
            confirmationMotDePasse = "";

        } catch (Exception e) {
            context.addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_ERROR,
                "Erreur lors du changement du mot de passe", null));
        }
    }

    // =========================
    // Déconnexion
    // =========================
    public String deconnexion() {
        FacesContext.getCurrentInstance()
                    .getExternalContext()
                    .invalidateSession();
        return "/login.xhtml?faces-redirect=true";
    }

    // =========================
    // Getters & Setters
    // =========================
    public Utilisateur getUtilisateur() {
        return utilisateur;
    }

    public void setUtilisateur(Utilisateur utilisateur) {
        this.utilisateur = utilisateur;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getAncienMotDePasse() {
        return ancienMotDePasse;
    }

    public void setAncienMotDePasse(String ancienMotDePasse) {
        this.ancienMotDePasse = ancienMotDePasse;
    }

    public String getNouveauMotDePasse() {
        return nouveauMotDePasse;
    }

    public void setNouveauMotDePasse(String nouveauMotDePasse) {
        this.nouveauMotDePasse = nouveauMotDePasse;
    }

    public String getConfirmationMotDePasse() {
        return confirmationMotDePasse;
    }

    public void setConfirmationMotDePasse(String confirmationMotDePasse) {
        this.confirmationMotDePasse = confirmationMotDePasse;
    }
}
