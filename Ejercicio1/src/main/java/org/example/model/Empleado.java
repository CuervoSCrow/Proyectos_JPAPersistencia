package org.example.model;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.*;
import java.time.LocalDate;
import java.util.Date;

@Entity
@Table(name="empleados")
@Getter @Setter @NoArgsConstructor
public class Empleado {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String nombre;

    private String apellidos;

    private String cargo;

    private char sexo;

    private Date fecha;

    @ManyToOne
    @JoinColumn(name="departamento_name")
    private Departamento departamento;

    public Empleado(int id){
        super();
        this.id=id;
    }

    public Empleado(String nombre,
                    String apellidos,
                    String cargo, char sexo,
                    Date fecha,
                    Departamento departamento) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.cargo = cargo;
        this.sexo = sexo;
        this.fecha = fecha;
        this.departamento = departamento;
    }

    @Override
    public String toString() {
        return "Empleado{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", apellidos='" + apellidos + '\'' +
                ", cargo='" + cargo + '\'' +
                ", sexo=" + sexo +
                ", fecha=" + fecha +
                '}';
    }
}
