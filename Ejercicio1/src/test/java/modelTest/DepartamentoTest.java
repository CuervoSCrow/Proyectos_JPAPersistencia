package modelTest;

import org.example.model.Departamento;
import org.junit.Test;
import test.TestUnitJpa;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;

public class DepartamentoTest extends TestUnitJpa {

    @Test
    public  void entityManagerFactoryOK(){
        assertNotNull(emf);
    }

    @Test
    public void entityManagerOk(){
        assertNotNull(em);
    }

    @Test
    public void getDepartamento(){
        Departamento departamento = em.find(Departamento.class,"Direccion General");
        assertEquals("Cecilia Mora",departamento.getResponsable());
    }

    @Test
    public void deleteDepartamento(){
        Departamento departamento = em.find(Departamento.class,"Direccion General");
        em.getTransaction().begin();
        em.remove(departamento);
        em.getTransaction().commit();
        Departamento departementoBorrado = em.find(Departamento.class,"Direccion General");
        assertNull(departementoBorrado);
    }

    @Test
    public void insertarDepartamento(){
        em.getTransaction().begin();
        Departamento departamentoNuevo = new Departamento(
                "Recursos Humanos",
                "Juana de Arco");
        em.persist(departamentoNuevo);
        em.getTransaction().commit();
        Departamento departamentoInsertado = em.find(Departamento.class,"Recursos Humanos");
        assertNotNull(departamentoInsertado);

    }

}
