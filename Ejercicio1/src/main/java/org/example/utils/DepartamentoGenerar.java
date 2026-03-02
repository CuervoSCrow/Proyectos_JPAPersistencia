package org.example.utils;

import org.example.model.Departamento;

import javax.persistence.TypedQuery;
import java.util.List;

public class DepartamentoGenerar extends JpaGenerar{
    public List<Departamento> getAllDepartamentos(){
//        JpaGenerar.setupStatic();
        this.setup();
        TypedQuery<Departamento> query = em.createQuery(
                "SELECT d FROM Departamento d", Departamento.class);
        List<Departamento> resultado = query.getResultList();
        this.tearDown();
        return resultado;
    }

    public void generarDepartamento(Departamento departamento){
        System.out.println("Generar Departamento "+departamento.getNombre());
//        JpaGenerar.setupStatic();
        this.setup();
        try {
            em.getTransaction().begin();
            em.persist(departamento);
            em.getTransaction().commit();
            System.out.println("Departamento " + departamento.getNombre() + " creado");
        }catch(Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw e;
        }finally {
            this.tearDown();
        }
//        JpaGenerar.tearDownStatic();
    }

    public void encontrarDepartamento(String buscar){
//        JpaGenerar.setupStatic();
        this.setup();
        try {
            Departamento departamentoEncontrado = em.find(Departamento.class, buscar);
            if (departamentoEncontrado != null) {
                System.out.println("Departamento " + departamentoEncontrado.getNombre() + " encontrado !!");
                System.out.println("Responsable: " + departamentoEncontrado.getResponsable());
            }
        }finally {
            this.tearDown();
        }

//        JpaGenerar.tearDownStatic();
    }

    public void borrarDepartamento(String eliminar){
//        JpaGenerar.setupStatic();
        this.setup();
        try{
            Departamento departamentoEliminar = em.find(Departamento.class,eliminar);
            if(departamentoEliminar!=null) {
                String nombre = departamentoEliminar.getNombre();
                em.getTransaction().begin();
                em.remove(departamentoEliminar);
                em.getTransaction().commit();
                System.out.println("Departamento " + nombre + " eliminado...");
            }
        }finally {
            this.tearDown();
//        JpaGenerar.tearDownStatic();
        }
    }
}
