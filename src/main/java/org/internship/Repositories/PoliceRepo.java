package org.internship.Repositories;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import org.internship.EmFactory;
import org.internship.Entities.Police;
import org.internship.Entities.Vehicle;

public class PoliceRepo {
    private EntityManager em;

    public PoliceRepo(){
        this.em = EmFactory.getEntityManager();
    }

    public void create(Police Police){
        EntityTransaction et = em.getTransaction();
        et.begin();
        em.persist(Police);
        et.commit();
    }

    public Police read(Long Id){
        EntityTransaction et = em.getTransaction();
        et.begin();
        Police Police = em.find(Police.class, Id);
        if(Police==null){
            throw new IllegalArgumentException("Polici nuk ndodhet ne DB");
        } else {
            return Police;
        }
    }

    public void update(Police Police){
        EntityTransaction et = em.getTransaction();
        et.begin();
        if(!em.contains(Police)){
            throw new IllegalArgumentException("Polici nuk mund te behet update, nuk ndodhet ne DB");
        } else {
            em.merge(Police);
        }
        et.commit();
    }

    public void delete(Police Police){
        EntityTransaction et = em.getTransaction();
        et.begin();
        if(!em.contains(Police)){
            throw new IllegalArgumentException("Polici nuk mund te fshihet, nuk ndodhet ne DB");
        } else {
            em.remove(Police);
        }
        et.commit();
    }

    public void delete(Long Id){
        EntityTransaction et = em.getTransaction();
        et.begin();
        Police Police = em.find(Police.class, Id);
        if(Police == null){
            throw new IllegalArgumentException("Polici nuk mund te fshihet, nuk ndodhet ne DB");
        } else {
            em.remove(Police);
        }
        et.commit();
    }

    public Police findPoliceByBadgeNumber(Long badgeId) {
        return em.createQuery(
                        "SELECT v FROM Police v WHERE v.badge = :badge",
                        Police.class
                )
                .setParameter("badge", badgeId)
                .getResultStream()
                .findFirst()
                .orElse(null);
    }
}
