package org.internship.Repositories;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import org.internship.EmFactory;
import org.internship.Entities.Human;

public class HumanRepo {
    private EntityManager em;

    public HumanRepo(){
        this.em = EmFactory.getEntityManager();
    }

    public void create(Human human){
        EntityTransaction et = em.getTransaction();
        et.begin();
        em.persist(human);
        et.commit();
    }

    public Human read(Long Id){
        EntityTransaction et = em.getTransaction();
        et.begin();
        Human human = em.find(Human.class, Id);
        if(human==null){
            throw new IllegalArgumentException("Njeriu nuk ndodhet ne DB");
        } else {
            return human;
        }
    }

    public void update(Human human){
        EntityTransaction et = em.getTransaction();
        et.begin();
        if(!em.contains(human)){
            throw new IllegalArgumentException("Njeriu nuk mund te behet update, nuk ndodhet ne DB");
        } else {
            em.merge(human);
        }
        et.commit();
    }

    public void delete(Human human){
        EntityTransaction et = em.getTransaction();
        et.begin();
        if(!em.contains(human)){
            throw new IllegalArgumentException("Njeriu nuk mund te fshihet, nuk ndodhet ne DB");
        } else {
            em.remove(human);
        }
        et.commit();
    }

    public void delete(Long Id){
        EntityTransaction et = em.getTransaction();
        et.begin();
        Human human = em.find(Human.class, Id);
        if(human == null){
            throw new IllegalArgumentException("Njeriu nuk mund te fshihet, nuk ndodhet ne DB");
        } else {
            em.remove(human);
        }
        et.commit();
    }
}
