package test;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;



public class TestUnitJpa {
    public static final String BD = "curso";
    public static EntityManagerFactory emf;
    protected EntityManager em;

    @BeforeClass
    public static void setupStatic() {
        Persistence.generateSchema(BD, null);
        emf = Persistence.createEntityManagerFactory(BD);
    }

    @Before
    public void setup(){
        em= emf.createEntityManager();
    }

    @After
    public void tearDown(){
        em.clear();
        em.close();
    }

    @AfterClass
    public static void tearDownStatic(){
        emf.close();
    }


}