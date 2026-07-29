package org.internship.Repositories;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import org.internship.EmFactory;
import org.internship.Entities.Citizen;

public class CitizenRepo {

    public void create(Citizen citizen) {
        EntityManager em = EmFactory.getEntityManager();
        EntityTransaction et = em.getTransaction();

        try {
            et.begin();
            em.persist(citizen);
            et.commit();
        } catch (Exception e) {
            if (et.isActive()) {
                et.rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }

    public Citizen read(Long id) {
        EntityManager em = EmFactory.getEntityManager();

        try {
            Citizen citizen = em.find(Citizen.class, id);

            if (citizen == null) {
                throw new IllegalArgumentException("Qytetari nuk ndodhet ne DB");
            }

            return citizen;
        } finally {
            em.close();
        }
    }

    public void update(Citizen citizen) {
        EntityManager em = EmFactory.getEntityManager();
        EntityTransaction et = em.getTransaction();

        try {
            et.begin();

            Citizen existing = em.find(Citizen.class, citizen.getId());
            if (existing == null) {
                throw new IllegalArgumentException("Qytetari nuk ndodhet ne DB");
            }

            em.merge(citizen);
            et.commit();

        } catch (Exception e) {
            if (et.isActive()) {
                et.rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }

    public void delete(Citizen citizen) {
        EntityManager em = EmFactory.getEntityManager();
        EntityTransaction et = em.getTransaction();

        try {
            et.begin();

            Citizen existing = em.find(Citizen.class, citizen.getId());
            if (existing == null) {
                throw new IllegalArgumentException("Qytetari nuk ndodhet ne DB");
            }

            em.remove(existing);
            et.commit();

        } catch (Exception e) {
            if (et.isActive()) {
                et.rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }

    public void delete(Long id) {
        EntityManager em = EmFactory.getEntityManager();
        EntityTransaction et = em.getTransaction();

        try {
            et.begin();

            Citizen citizen = em.find(Citizen.class, id);

            if (citizen == null) {
                throw new IllegalArgumentException("Qytetari nuk mund te fshihet, nuk ndodhet ne DB");
            }

            em.remove(citizen);
            et.commit();

        } catch (Exception e) {
            if (et.isActive()) {
                et.rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }

    public Citizen findCitizenByPassport(Long passportId) {
        EntityManager em = EmFactory.getEntityManager();

        try {
            return em.createQuery(
                            "SELECT c FROM Citizen c WHERE c.passportId = :passportId",
                            Citizen.class
                    )
                    .setParameter("passportId", passportId)
                    .getResultStream()
                    .findFirst()
                    .orElse(null);
        } finally {
            em.close();
        }
    }
}