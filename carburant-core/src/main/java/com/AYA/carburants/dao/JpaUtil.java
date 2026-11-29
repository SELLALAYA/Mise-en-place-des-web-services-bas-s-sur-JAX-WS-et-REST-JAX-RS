package com.AYA.carburants.dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class JpaUtil {
    private static final EntityManagerFactory EMF =
            Persistence.createEntityManagerFactory("carburantsPU");

    public static EntityManager em() {
        return EMF.createEntityManager();
    }
}