package com.juseddesafio.gestiondelibros.service;

import com.juseddesafio.gestiondelibros.model.DatosAutor;
import com.juseddesafio.gestiondelibros.model.DatosGenerales;
import com.juseddesafio.gestiondelibros.model.DatosLibros;
import com.juseddesafio.gestiondelibros.model.Libro;
import com.juseddesafio.gestiondelibros.repositorio.ILibroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Service
public class LibroService {

    private ConsumoAPI consumoAPI;
    private ConvertirDatos conversor;
    private String URL_BASE = "https://gutendex.com/books/";
    @Autowired
    private ILibroRepository repositorio;



    public LibroService (ILibroRepository repository,ConsumoAPI consumoAPI,ConvertirDatos conversor) {
        this.repositorio = repository;
        this.consumoAPI = consumoAPI;
        this.conversor =  conversor;
    }

    public DatosLibros getDatosLibros (String nombreDelLibro){
        var json = consumoAPI.obtenerDatos(URL_BASE + "?search"+ nombreDelLibro.replace(" ","+"));
        var datosBusqueda = conversor.obtenerDatos(json, DatosGenerales.class);
        Optional<DatosLibros> libroBuscado = datosBusqueda.resultados().stream()
                .filter(l -> l.titulo().toLowerCase().contains(nombreDelLibro.toLowerCase()))
                .findFirst();
        if (libroBuscado.isPresent()) {
            DatosLibros libro = libroBuscado.get();
            System.out.println("Libro Encontrado");
            System.out.println("----Informacion Del Libro----");
            System.out.println("Titulo: " + libro.titulo());
            DatosAutor autor = libro.autor().get(0);
            System.out.println("Autor : " + autor.nombre());
            //Mostrar Periodo de vida del Autor
            String periodoVida = (autor.fechaDeNacimiento() != null && autor.deathYear() != null)
                    ? String.format("%d - %d", autor.fechaDeNacimiento(), autor.deathYear())
                    : "Período no disponible";
            System.out.println("Período: " + periodoVida);
            System.out.println("Idiomas: " + libro.idioma());
            System.out.println("------------------------------");
            return libroBuscado.get();
        } else {
            System.out.println("Libro no encontrado");
        }
        System.out.println(json);
        System.out.println(datosBusqueda);
        DatosLibros datos = conversor.obtenerDatos(json, DatosLibros.class);
        return datos;
    }


    public List<Libro> listarLibrosPorIdiomas (String idioma){

        //Verificar que el idioma sea valido
        if (!idioma.equals("en") && !idioma.equals("es")) {
            System.out.println("Error: Solo se aceptan 'en' para inglés o 'es' para español");
        }
        //Buscar Libros
        List<Libro> librosPorIdioma = repositorio.findByIdioma(idioma.toLowerCase());

        if(librosPorIdioma.isEmpty()) {
            throw new IllegalArgumentException("No tenemos libros en ese idioma");
        }

        return librosPorIdioma;
    }


    public long contarLibrosPorIdioma(String idioma) {
        return listarLibrosPorIdiomas(idioma).stream()
                .filter(libro -> libro.getIdioma() != null)
                .filter(libro -> Arrays.asList(libro.getIdioma()).contains(idioma.toLowerCase()))
                .count();
    }
}

