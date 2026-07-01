package org.internship.Repositories;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import org.internship.EmFactory;
import org.internship.Entities.Payment;

public class PaymentRepo {
    private EntityManager em;

    public PaymentRepo(){
        this.em = EmFactory.getEntityManager();
    }

    public void create(Payment payment){
        EntityTransaction et = em.getTransaction();
        et.begin();
        em.persist(payment);
        et.commit();
    }

    public Payment read(Long Id){
        return em.find(Payment.class, Id);
    }

    public void update(Payment payment){
        EntityTransaction et = em.getTransaction();
        et.begin();
        Payment payment1 = em.find(Payment.class, payment.getId());
        if(payment1==null){
            throw new IllegalArgumentException("Pagesa nuk ndohet ne DB");
        } else {
            em.merge(payment);
        }
        et.commit();
    }

    public void delete(Long id) {
        EntityTransaction et = em.getTransaction();
        et.begin();

        Payment payment = em.find(Payment.class, id);

        if (payment == null) {
            throw new IllegalArgumentException("Pagesa nuk ndodhet ne DB");
        }

        em.remove(payment);

        et.commit();
    }

}
