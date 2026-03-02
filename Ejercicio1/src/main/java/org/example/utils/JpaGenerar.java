package org.example.utils;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public abstract class JpaGenerar {
    public static final String BD ="curso";
    public static EntityManagerFactory emf;
    protected  EntityManager em;

    public static void setupStatic(){
        try {
            Persistence.generateSchema(BD, null);
            emf = Persistence.createEntityManagerFactory(BD);
            System.out.println("Creamos la persistencia");
        } catch (Exception e) {
            System.err.println("Error al crear el EntityManagerFactory "+e.getMessage());
            throw e;
        }
    }

    public void setup(){
        if(em==null){
            setupStatic();
        }
        em = emf.createEntityManager();
        System.out.println("Se crea el Entity Manager");
    }

    public void tearDown(){
        if(em!=null && em.isOpen()) {
            em.clear();
            em.close();
            System.out.println("Se cierra el Entity Manager");
        }
        em=null;
    }

    public static void tearDownStatic(){
        if(emf!=null && emf.isOpen()){
            emf.close();
            System.out.println("Se cierra el EntityManagerFactory");
        }
        emf=null;
    }
}
