package com.indonesia.udbl.jakartamissionudbl.business;

import com.indonesia.udbl.jakartamissionudbl.entities.Lieu;
import jakarta.ejb.LocalBean;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import java.util.List;

@Stateless
@LocalBean
public class LieuEntrepriseBean {

    @PersistenceContext(unitName = "indonesiaPU")
    private EntityManager em;

    // ---------------- Ajouter un lieu ----------------
    @Transactional
    public void ajouterLieuEntreprise(String nom, String description, double latitude, double longitude) {
        Lieu lieu = new Lieu(nom, description, latitude, longitude);
        em.persist(lieu);
    }

    // ---------------- Liste tous les lieux ----------------
    public List<Lieu> listerTous() {  // utilisé par VisiteBean
        return em.createQuery("SELECT l FROM Lieu l", Lieu.class).getResultList();
    }

    public List<Lieu> listerTousLesLieux() {
        return em.createQuery("SELECT l FROM Lieu l", Lieu.class).getResultList();
    }

    // ---------------- Supprimer un lieu ----------------
    @Transactional
    public void supprimerLieu(Integer id) {
        Lieu lieu = em.find(Lieu.class, id);
        if (lieu != null) {
            em.remove(lieu);
        }
    }

    // ---------------- Trouver un lieu par ID ----------------
    public Lieu trouverLieuParId(Integer id) {
        return em.find(Lieu.class, id);
    }

    // ---------------- Méthode compatible VisiteBean ----------------
    public Lieu find(Integer id) {
        if (id == null) return null;
        return em.find(Lieu.class, id);
    }
}
