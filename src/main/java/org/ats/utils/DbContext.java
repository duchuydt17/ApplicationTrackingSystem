package org.ats.utils;

import jakarta.persistence.EntityManager;
import jakarta.persistence.Persistence;

public class DbContext {
    private static EntityManager entityManager;

    public static EntityManager getEntityManager() {
        entityManager = Persistence.createEntityManagerFactory("ats-jpa-unit").createEntityManager();
        return entityManager;
    }
}

//However, the DbContext implementation is actually a flawed singleton: it assigns to the static field but never checks if it already exists, creating a new EntityManager on every call instead of reusing the cached one (and leaking the old one). A proper singleton would guard with if (entityManager == null) before creating.