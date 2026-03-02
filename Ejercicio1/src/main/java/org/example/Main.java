package org.example;

import org.example.model.Departamento;
import org.example.model.Empleado;
import org.example.utils.DepartamentoGenerar;
import org.example.utils.EmpleadoGenerar;
import org.example.utils.JpaGenerar;

import java.util.Date;
import java.util.List;

import static java.lang.System.err;
import static java.lang.System.out;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        JpaGenerar.setupStatic();
        try{
            mockDemoA();
            mockDemoB();
            mockDemoC();
            mockDemoD();
            mockDemoE();
            mockDemoF();
            mockDemoG();
            mockDemoH();
        }finally {
            JpaGenerar.tearDownStatic();
        }


    }

    public static void mockDemoH(){
        DepartamentoGenerar departamentoGenerar = new DepartamentoGenerar();
        List<Departamento> listaDepartamento = departamentoGenerar.getAllDepartamentos();
        out.println("Departamentos: ");
        if(listaDepartamento.isEmpty()){
            out.println("No hay departamentos en la base de datos");
        }else{
            for(Departamento departamento: listaDepartamento) {
                out.println(departamento);
            }
        }
//        departamentoGenerar.tearDown();
//        JpaGenerar.tearDownStatic();
//        System.exit(0);
    }

    public static void mockDemoG(){
        EmpleadoGenerar empleadoGenerar = new EmpleadoGenerar();
        List<Empleado> listaEmpleado = empleadoGenerar.getAllEmpleados();
        System.out.println("Empleados: ");
        if(listaEmpleado.isEmpty()){
            out.println("No hay empleados en la base de datos");
        }else {
            for (Empleado empleado : listaEmpleado) {
                out.println(empleado);
            }
        }
//        empleadoGenerar.tearDown();
//        JpaGenerar.tearDownStatic();
//        System.exit(0);
    }

    public static void mockDemoF(){
        EmpleadoGenerar empleadoEliminar = new EmpleadoGenerar();
        int eliminar=3;
        try{
            empleadoEliminar.borrarEmpleado(eliminar);
        }catch(Exception ex){
            ex.printStackTrace();
        }
//        System.exit(0);
    }
    public static void mockDemoE(){
        DepartamentoGenerar departamentoEliminar= new DepartamentoGenerar();
        String eliminar="Recursos Humanos";
        try{
            departamentoEliminar.borrarDepartamento(eliminar);
        }catch(Exception ex){
            ex.printStackTrace();
        }
//        System.exit(0);
    }
    public static void mockDemoD(){
        DepartamentoGenerar departamentoEncontrar = new DepartamentoGenerar();
        String buscar="Ventas";
        try{
            departamentoEncontrar.encontrarDepartamento(buscar);
        }catch(Exception ex){
            err.println("Ha ocurrido una exception en D!!!!");
            ex.printStackTrace();
        }
//        System.exit(0);
    }

    public static void mockDemoC(){
        EmpleadoGenerar empleadoEncontrar = new EmpleadoGenerar();
        int buscar=1;
        try{
            empleadoEncontrar.encontrarEmpleado(buscar);
        }catch (Exception ex){
            err.println("Ha ocurrido una excepción C");
            ex.printStackTrace();
        }
//        System.exit(0);
    }

    public static void mockDemoB(){
        EmpleadoGenerar empleadoGenerar = new EmpleadoGenerar();
        Empleado empleadoVendedor = new Empleado();
        empleadoVendedor.setNombre("Gonzalo");
        empleadoVendedor.setApellidos("Fajardo Perez");
        empleadoVendedor.setCargo("Vendedor");
        empleadoVendedor.setSexo('M');
        empleadoVendedor.setFecha(new Date());
        empleadoVendedor.setDepartamento(null);
        try{
            empleadoGenerar.generarEmpleado(empleadoVendedor);
        }catch(RuntimeException re){
            err.println("Ha ocurrido un RunetimeException B");
        }
//        System.exit(0);

    }
    public static void mockDemoA(){
        DepartamentoGenerar departamentoGenerar = new DepartamentoGenerar();
        Departamento departamentoVentas = new Departamento();
        departamentoVentas.setEmpleados(null);
        departamentoVentas.setNombre("Ventas");
        departamentoVentas.setResponsable("Luis Alcantara");
        try{
            departamentoGenerar.generarDepartamento(departamentoVentas);
        }catch(NullPointerException npe){
            npe.printStackTrace();
        }catch(RuntimeException re){
            err.println("Ha ocurrido un RuntimeException A !!");
        }
//        System.exit(0);
    }




}