package org.example.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "departamentos")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Departamento {

    @Id
    private String nombre;

    @Column(name = "responsable",length = 50, nullable = false)
    private String responsable;

    @OneToMany(mappedBy = "departamento")
    List<Empleado> empleados;

    public Departamento(String nombre, String responsable){
        super();
        this.nombre=nombre;
        this.responsable=responsable;
    }
    @Override
    public String toString() {
        return "Departamento{" +
                "nombre='" + nombre + '\'' +
                ", responsable='" + responsable + '\'' +
                '}';
    }
}
