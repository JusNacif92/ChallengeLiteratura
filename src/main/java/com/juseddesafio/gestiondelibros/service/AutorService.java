package com.juseddesafio.gestiondelibros.service;

import com.juseddesafio.gestiondelibros.model.Autor;
import com.juseddesafio.gestiondelibros.model.DatosAutor;
import com.juseddesafio.gestiondelibros.model.DatosGenerales;
import com.juseddesafio.gestiondelibros.repositorio.IAutorRepository;
import com.juseddesafio.gestiondelibros.repositorio.ILibroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;


@Service
public class AutorService {

    private  ConsumoAPI consumoApi;
    private  ConvertirDatos conversor;
    private final String URL_BASE = "https://gutendex.com/books/";

    @Autowired
    private  IAutorRepository repositorioAutor;

    @Autowired
    public AutorService(IAutorRepository repositorioAutor, ConsumoAPI consumoApi, ConvertirDatos conversor) {
        this.consumoApi = consumoApi;
        this.conversor = conversor;
        this.repositorioAutor = repositorioAutor;
    }

    public Optional<DatosAutor> getDatosAutor(String nombreAutor){
        try {
            var json = consumoApi.obtenerDatos((URL_BASE + "?search=" + nombreAutor.replace(" ", "+")));
            var datosAutorBusqueda = conversor.obtenerDatos(json, DatosGenerales.class);

            Optional<DatosAutor> autoresEncontrados = datosAutorBusqueda.resultados().stream()
                    .filter(Objects::nonNull) // Filtra libros null
                    .flatMap(libro -> {
                        List<DatosAutor> autores = libro.autor();
                        return autores != null ? autores.stream() : Stream.empty();
                    })
                    .filter(autor -> autor != null && autor.nombre() != null)
                    .filter(autor -> autor.nombre().toLowerCase().contains(nombreAutor.toLowerCase()))
                    .findFirst();
            if (autoresEncontrados.isPresent()) {
                DatosAutor autor = autoresEncontrados.get();
                System.out.println("\n--- AUTOR ENCONTRADO ---");
                System.out.println("Nombre Autor: " + autor.nombre());
                System.out.println("Fecha de Nacimiento: " + autor.fechaDeNacimiento());
                System.out.println("Fecha de Fallecimiento: " + autor.deathYear());

                // Mostrar libros relacionados
                System.out.println("\nLibros encontrados:");
                datosAutorBusqueda.resultados().stream()
                        .filter(libro -> libro.autor().stream()
                                .anyMatch(a -> a.nombre().equalsIgnoreCase(autor.nombre())))
                        .forEach(libro -> System.out.println("- " + libro.titulo()));

            } else {
                System.out.println("No se encontro el nombre del autor: " + nombreAutor);
            }
            return autoresEncontrados;
        } catch (Exception e) {
            System.err.println("Error al buscar autor: " + e.getMessage());
            return Optional.empty();
        }
    }

    //EncuentraAutoresVivos
    public List<Autor> encuentraAutoresVivosEnPeriodo(Integer añoNacimiento, Integer añoFallecimiento){
        if(añoNacimiento>añoFallecimiento){
            throw new  IllegalArgumentException ("El año de nacimiento no puede ser mayor al año de fallecimiento del autor");
        }

        List<Autor> autores = repositorioAutor.findAll();

        return autores.stream()
                .filter(a -> a.getFechaDeNacimiento() != null && a.getFechaDeNacimiento() >= añoNacimiento)
                .filter(a -> a.getDeathYear() == null || a.getDeathYear() <= añoFallecimiento)
                .collect(Collectors.toList());
    }


}
