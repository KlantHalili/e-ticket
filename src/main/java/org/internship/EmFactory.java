package org.internship;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class EmFactory {
        private static final EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("jpa-example-pu");

        public static EntityManager getEntityManager() {
                return emf.createEntityManager();
        }
}