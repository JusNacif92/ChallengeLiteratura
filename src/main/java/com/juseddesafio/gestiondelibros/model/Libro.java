package com.juseddesafio.gestiondelibros.model;

import jakarta.persistence.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Entity
@Table(name = "libro")

public class Libro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String titulo;
    private Double numeroDescargas;
    private Integer numeroID;
    private String autor;
    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(
            name = "libro_idiomas", // nombre de la tabla secundaria
            joinColumns = @JoinColumn(name = "libro_id") // FK a Libro
    )
    @Column(name = "idioma")
    private List <String> idioma;

    //Constructor vacio para que Hibernate pueda Instanciar Objetos en un Base de Datos  JPA
    public Libro() {
    }

    //Constructor usado para poder instanciar objetos de la clase Libro
    public Libro(DatosLibros datosLibros) {
        this.titulo = datosLibros.titulo();
        this.numeroDescargas = datosLibros.numeroDescargas();
        this.numeroID = datosLibros.numeroID();
        this.idioma=datosLibros.idioma();
        if (datosLibros.autor() == null || datosLibros.autor().isEmpty()) {
            throw new IllegalArgumentException("La lista de autores no puede ser nula o vacía");
        }
        // Validar que el primer autor no sea null
        if (datosLibros.autor() == null || datosLibros.autor().isEmpty()) {
            throw new IllegalArgumentException("El primer autor no puede ser nulo");
        } else {
            // Tomar el nombre del primer autor (o concatenar todos si hay varios)
            this.autor = datosLibros.autor().stream()
                    .map(DatosAutor::nombre)
                    .collect(Collectors.joining(", "));
        }

        System.out.println("Autores recibidos: " + datosLibros.autor());
        System.out.println("Primer autor: " + (datosLibros.autor().isEmpty() ? "Vacío" : datosLibros.autor().get(0)));
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Double getNumeroDescargas() {
        return numeroDescargas;
    }

    public void setNumeroDescargas(Double numeroDescargas) {
        this.numeroDescargas = numeroDescargas;
    }

    public Integer getNumeroID() {
        return numeroID;
    }

    public void setNumeroID(Integer numeroID) {
        this.numeroID = numeroID;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public List<String> getIdioma() {
        return idioma;
    }

    public void setIdioma(List<String> idioma) {
        this.idioma = idioma;
    }

}
