package org.internship.Repositories;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import org.internship.EmFactory;
import org.internship.Entities.Vehicle;

public class VehicleRepo {
    private EntityManager em;

    public VehicleRepo(){
        this.em = EmFactory.getEntityManager();
    }

    public void create(Vehicle vehicle){
        EntityTransaction et = em.getTransaction();
        et.begin();
        em.persist(vehicle);
        et.commit();
    }

    public Vehicle read(Long Id){
        return em.find(Vehicle.class, Id);
    }

    public void update(Vehicle vehicle){
        EntityTransaction et = em.getTransaction();
        et.begin();
        Vehicle vehicle1 = em.find(Vehicle.class, vehicle.getId());
        if(vehicle1==null){
            throw new IllegalArgumentException("Makina nuk ndohet ne DB");
        } else {
        em.merge(vehicle);
        }
        et.commit();
    }

    public void delete(Long id) {
        EntityTransaction et = em.getTransaction();
        et.begin();

        Vehicle vehicle = em.find(Vehicle.class, id);

        if (vehicle == null) {
            throw new IllegalArgumentException("Makina nuk ndodhet ne DB");
        }

        em.remove(vehicle);

        et.commit();
    }

    public Vehicle findByPlate(String plate) {
        return em.createQuery(
                        "SELECT v FROM Vehicle v WHERE v.plate = :plate",
                        Vehicle.class
                )
                .setParameter("plate", plate)
                .getResultStream()
                .findFirst()
                .orElse(null);
    }

}
