package org.internship.Repositories;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import org.internship.EmFactory;
import org.internship.Entities.Citizen;

public class CitizenRepo {
    private EntityManager em;

    public CitizenRepo(){
        this.em = EmFactory.getEntityManager();
    }

    public void create(Citizen citizen){
        EntityTransaction et = em.getTransaction();
        et.begin();
        em.persist(citizen);
        et.commit();
    }

    public Citizen read(Long Id){
        EntityTransaction et = em.getTransaction();
        et.begin();
        Citizen human = em.find(Citizen.class, Id);
        if(human==null){
            throw new IllegalArgumentException("Qytetari nuk ndodhet ne DB");
        } else {
            return human;
        }
    }

    public void update(Citizen citizen){
        EntityTransaction et = em.getTransaction();
        et.begin();
        if(!em.contains(citizen)){
            throw new IllegalArgumentException("Qytetari nuk mund te behet update, nuk ndodhet ne DB");
        } else {
            em.merge(citizen);
        }
        et.commit();
    }

    public void delete(Citizen citizen){
        EntityTransaction et = em.getTransaction();
        et.begin();
        if(!em.contains(citizen)){
            throw new IllegalArgumentException("Qytetari nuk mund te fshihet, nuk ndodhet ne DB");
        } else {
            em.remove(citizen);
        }
        et.commit();
    }

    public void delete(Long Id){
        EntityTransaction et = em.getTransaction();
        et.begin();
        Citizen citizen = em.find(Citizen.class, Id);
        if(citizen == null){
            throw new IllegalArgumentException("Qytetari nuk mund te fshihet, nuk ndodhet ne DB");
        } else {
            em.remove(citizen);
        }
        et.commit();
    }
}
