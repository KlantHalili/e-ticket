package org.internship.Repositories;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import org.internship.EmFactory;
import org.internship.Entities.Fine;

import java.util.ArrayList;
import java.util.List;

public class FineRepo {
    private EntityManager em;

    public FineRepo(){
        this.em = EmFactory.getEntityManager();
    }

    public void create(Fine fine){
        EntityTransaction et = em.getTransaction();
        et.begin();
        em.persist(fine);
        et.commit();
    }

    public Fine read(Long Id){
        return em.find(Fine.class, Id);
    }

    public void update(Fine fine){
        EntityTransaction et = em.getTransaction();
        et.begin();
        Fine fine1 = em.find(Fine.class, fine.getId());
        if(fine1==null){
            throw new IllegalArgumentException("Gjoba nuk ndohet ne DB");
        } else {
            em.merge(fine);
        }
        et.commit();
    }

    public void delete(Long id) {
        EntityTransaction et = em.getTransaction();
        et.begin();

        Fine fine = em.find(Fine.class, id);

        if (fine == null) {
            throw new IllegalArgumentException("Gjoba nuk ndodhet ne DB");
        }

        em.remove(fine);

        et.commit();
    }

    public List<Fine> findAllFines(){
        return em.createQuery("SELECT f FROM Fine f", Fine.class)
                .getResultList();
    }

    public List<Fine> findByCitizenId(Long citizenId) {
        return em.createQuery(
                        "SELECT f FROM Fine f WHERE f.vehicle.citizen.id = :citizenId",
                        Fine.class
                )
                .setParameter("citizenId", citizenId)
                .getResultList();
    }

}
