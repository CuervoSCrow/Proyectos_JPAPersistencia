package org.example.utils;

import org.example.model.Empleado;

import javax.persistence.TypedQuery;
import java.util.List;

public class EmpleadoGenerar extends JpaGenerar{

    public List<Empleado> getAllEmpleados() {
//        JpaGenerar.setupStatic();
//        this.tearDown();
        List<Empleado> resultado = null;
        try {
            this.setup();
            TypedQuery<Empleado> query = em.createQuery(
                    "SELECT e FROM Empleado e", Empleado.class
            );
            resultado = query.getResultList();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (em != null) {
                this.tearDown();
            }
        }
        return resultado;
    }




    public void generarEmpleado(Empleado empleado){
        try {
            this.setup();
            System.out.println("Generar Empelado " + empleado.getCargo());
            em.getTransaction().begin();
            em.persist(empleado);
            em.getTransaction().commit();
            System.out.println("Empleado " + empleado.getCargo() + " creado...");
        }catch(Exception e){
            if(em!=null &&em.getTransaction().isActive()){
                em.getTransaction().rollback();
            }
            throw  new RuntimeException("Error al crear empleado e");
        }finally {
            if(em!=null){
                this.tearDown();
            }
        }
    }

    public void encontrarEmpleado(int buscar){
        try{
            this.setup();
            Empleado empleadoEncontrado = em.find(Empleado.class,buscar);
            if(empleadoEncontrado!=null) {
                System.out.println(
                        "Empleado con id: " + empleadoEncontrado.getId() + " encontrado!!!");
                System.out.println(
                        "Nombre: " + empleadoEncontrado.getNombre() + " " + empleadoEncontrado.getApellidos());
                System.out.println("Cargo: " + empleadoEncontrado.getCargo());
                System.out.println(
                        "Sexo: " + (empleadoEncontrado.getSexo() == 'M' ? "Masculino" : "Femenino"));
                System.out.println("Departamento: " + empleadoEncontrado.getDepartamento().getNombre());
            }else{
                System.out.println("No se encontro el empleado con id: "+buscar);
            }
        }finally {
            if(em!=null){
                this.tearDown();
            }
        }
    }

    public void borrarEmpleado(int eliminar){
        try {
            this.setup();
            Empleado empleadoEliminar = em.find(Empleado.class, eliminar);

            if (empleadoEliminar != null) {
                em.getTransaction().begin();
                em.remove(empleadoEliminar);
                em.getTransaction().commit();
                System.out.println("Empleado " + eliminar + " eliminado");
            }else{
                System.out.println("No se encontro el empeado con id: "+eliminar);
            }
        }finally{
            if (em != null) {
                this.tearDown();
            }
        }
    }
}
