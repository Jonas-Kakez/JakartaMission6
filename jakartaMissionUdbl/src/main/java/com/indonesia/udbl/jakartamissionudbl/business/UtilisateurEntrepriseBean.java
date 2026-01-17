package com.indonesia.udbl.jakartamissionudbl.business;

import com.indonesia.udbl.jakartamissionudbl.entities.Utilisateur;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.mindrot.jbcrypt.BCrypt;

@Stateless
public class UtilisateurEntrepriseBean {

    @PersistenceContext(unitName = "indonesiaPU")
    private EntityManager em;

    // =========================
    // Ajouter utilisateur
    // =========================
    public void ajouterUtilisateurEntreprise(String username, String email, String motDePasse, String description) {
        Utilisateur utilisateur = new Utilisateur();
        utilisateur.setUsername(username);
        utilisateur.setEmail(email);
        utilisateur.setMotDePasse(BCrypt.hashpw(motDePasse, BCrypt.gensalt()));
        utilisateur.setDescription(description);

        em.persist(utilisateur);
    }

    // =========================
    // Trouver utilisateur (login / vérification)
    // =========================
    public Utilisateur trouverUtilisateurParUsernameOuEmail(String username, String email) {
        try {
            TypedQuery<Utilisateur> query = em.createQuery(
                "SELECT u FROM Utilisateur u WHERE u.username = :username OR u.email = :email",
                Utilisateur.class
            );
            query.setParameter("username", username);
            query.setParameter("email", email);
            return query.getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
    }

    // =========================
    // Authentification (méthode à ajouter pour WelcomeBean)
    // =========================
    public Utilisateur authentifier(String email, String motDePasse) {
        try {
            TypedQuery<Utilisateur> query = em.createQuery(
                "SELECT u FROM Utilisateur u WHERE u.email = :email",
                Utilisateur.class
            );
            query.setParameter("email", email);
            Utilisateur utilisateur = query.getSingleResult();

            // Vérification du mot de passe hashé
            if (BCrypt.checkpw(motDePasse, utilisateur.getMotDePasse())) {
                return utilisateur;
            } else {
                return null;
            }

        } catch (NoResultException e) {
            return null; // utilisateur non trouvé
        }
    }

    // =========================
    // Mise à jour du profil
    // =========================
    public void mettreAJourUtilisateur(Utilisateur utilisateur) {
        em.merge(utilisateur);
    }

    // =========================
    // Changement de mot de passe
    // =========================
    public void changerMotDePasse(Utilisateur utilisateur, String nouveauMotDePasse) {
        String motDePasseHashe = BCrypt.hashpw(nouveauMotDePasse, BCrypt.gensalt());
        utilisateur.setMotDePasse(motDePasseHashe);
        em.merge(utilisateur);
    }
}
