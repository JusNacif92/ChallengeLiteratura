package com.juseddesafio.gestiondelibros.model;


import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "autor")
public class Autor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;
    private Integer fechaDeNacimiento;
    private Integer deathYear;
//    @OneToMany(mappedBy = "autor", cascade = CascadeType.ALL, orphanRemoval = true)
//    private List<Libro> libros = new ArrayList<>();

    public Autor(){}

    public Autor (DatosAutor datosAutor){
        this.nombre = Objects.requireNonNull(datosAutor.nombre(), "Nombre no puede ser null");
        this.fechaDeNacimiento = datosAutor.fechaDeNacimiento();
        this.deathYear = datosAutor.deathYear();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Integer getFechaDeNacimiento() {
        return fechaDeNacimiento;
    }

    public void setFechaDeNacimiento(Integer fechaDeNacimiento) {
        this.fechaDeNacimiento = fechaDeNacimiento;
    }

    public Integer getDeathYear() {
        return deathYear;
    }

    public void setDeathYear(Integer deathYear) {
        this.deathYear = deathYear;
    }

    @Override
    public String toString() {
        return "nombre='" + nombre + '\'' +
                ", fechaDeNacimiento=" + fechaDeNacimiento +
                ", deathYear=" + deathYear +
                '}';
    }
}
