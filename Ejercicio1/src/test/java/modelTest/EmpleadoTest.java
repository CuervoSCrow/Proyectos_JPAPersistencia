package modelTest;

import org.example.model.Departamento;
import org.example.model.Empleado;
import org.junit.Test;
import test.TestUnitJpa;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;

public class EmpleadoTest extends TestUnitJpa {
    @Test
    public void entityManagerFactoryOK(){
        assertNotNull(emf);
    }

     @Test
    public void entityManagerOK(){
        assertNotNull(em);
     }

     @Test
     public void selectEmpleado(){
        Empleado empleado = em.find(Empleado.class,1);
        assertEquals("Fernando",empleado.getNombre());
     }

     @Test
    public void seleccionarComentarioIniicalConsulta(){
        int total = em
                .createQuery("SELECT e FROM Empleado e")
                .getResultList()
                .size();
        assertEquals(1,total);
     }

     @Test
    public void seleccionarComentarioDeConsulta(){
        Departamento departamento = em.find(Departamento.class,"Direccion General");
        Empleado empleado = departamento.getEmpleados().get(0);
        assertEquals("Fernando",empleado.getNombre());
     }
}
