package com.indonesia.udbl.jakartamissionudbl.beans;

import com.indonesia.udbl.jakartamissionudbl.business.SessionManager;
import com.indonesia.udbl.jakartamissionudbl.business.UtilisateurEntrepriseBean;
import com.indonesia.udbl.jakartamissionudbl.entities.Utilisateur;
import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
import jakarta.inject.Named;

@Named("welcomeBean")
@RequestScoped
public class WelcomeBean {

    private String email;
    private String password;
    private String message;

    @Inject
    private UtilisateurEntrepriseBean utilisateurEntrepriseBean;

    @Inject
    private SessionManager sessionManager;

    // ---------------- Getters & Setters ----------------
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    // =========================
    // Authentification
    // =========================
    public String sAuthentifier() {

        Utilisateur utilisateur = utilisateurEntrepriseBean.authentifier(email, password);
        FacesContext context = FacesContext.getCurrentInstance();

        if (utilisateur != null) {
            // 🔹 Stocker directement l'objet Utilisateur dans la session
            sessionManager.createSession("user", utilisateur);

            return "home?faces-redirect=true";
        } else {
            message = "Email ou mot de passe incorrect !";
            context.addMessage(
                null,
                new FacesMessage(FacesMessage.SEVERITY_ERROR, message, null)
            );
            return null;
        }
    }
}
