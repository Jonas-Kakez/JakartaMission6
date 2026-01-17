package com.indonesia.udbl.jakartamissionudbl.business;

import com.indonesia.udbl.jakartamissionudbl.entities.Visite;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;

@Stateless
public class VisiteEntrepriseBean {

    @PersistenceContext(unitName = "indonesiaPU")
    private EntityManager em;

    // Enregistrer une visite
    public void enregistrer(Visite visite) {
        em.persist(visite);
    }

    // 🔹 Liste toutes les visites
    public List<Visite> listerToutes() {
        return em.createQuery("SELECT v FROM Visite v", Visite.class).getResultList();
    }
}
