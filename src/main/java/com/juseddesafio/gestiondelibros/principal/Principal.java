package com.juseddesafio.gestiondelibros.principal;

import com.juseddesafio.gestiondelibros.model.*;
import com.juseddesafio.gestiondelibros.repositorio.IAutorRepository;
import com.juseddesafio.gestiondelibros.repositorio.ILibroRepository;
import com.juseddesafio.gestiondelibros.service.AutorService;
import com.juseddesafio.gestiondelibros.service.LibroService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;


import java.util.*;

@Component
public class Principal {
    @Autowired
    private ILibroRepository repositorio;
    @Autowired
    private IAutorRepository repositorioAutor;
    Scanner lectura = new Scanner(System.in);


    @Autowired // Inyecta el servicio
    private LibroService libroService;

    @Autowired
    private AutorService autorService;


    //Buscar datos generales de Libros
    public void mostrarMenu() {

        var opcion = -1;
        while (opcion != 0) {
            var menu = """
                    ------------Bienvenido a tu Gesto de Libros -------------
                    1 - Buscar Libros
                    2 - Listar libros Registrados
                    3 - Buscar Autores
                    4 - Listar autores registrados
                    5 - Listar autores vivos en un  determinado año
                    6 - Listar libros por idioma
                    
                    0 - Salir
                    ----------------------------------------------------------""";

            System.out.println(menu);
            opcion = lectura.nextInt();
            lectura.nextLine();

            switch (opcion) {
                case 1:
                    System.out.println("¿Que libro necestias?");
                    buscarLibroWeb();
                    break;
                case 2:
                    System.out.println("Esta es tu lista de libros registrados");
                    imprimirListaLibros();
                    break;
                case 3:
                    System.out.println("¿Que autor buscas?");
                    buscarAutor();
                    break;
                case 4:
                    System.out.println("Impresion de Lista de Autores Registrados");
                    imprimirListaAutores();
                    break;
                case 5:
                    System.out.println("Listar autores de Año Predeterminado");
                    autoresVivosEnPredeterminadoAño();
                    break;
                case 6:
                    System.out.println("Listar Libros por Idioma");
                    buscarLibrosPorIdioma();
                    break;
                case 0:
                    System.out.println("Muchas gracias por su visita");
                default:
                    System.out.println("Valor no valido");
            }
        }
    }

    //modelando los datos de los libros
    private void buscarLibroWeb() {
        boolean libroEncontrado = false;

        while (!libroEncontrado) {
            try {
                System.out.println("Escribe el nombre del Libro que Quieres Buscar o salir");
                var nombreLibro = lectura.nextLine();

                if (nombreLibro.equalsIgnoreCase("salir")) {
                    return;
                }

                DatosLibros libroSolicitado = libroService.getDatosLibros(nombreLibro);
                if (libroSolicitado == null) {
                    throw new LibroNoEncontradoException("El libro '" + nombreLibro + "' no fue encontrado");
                }
                Libro libro = new Libro(libroSolicitado);
                repositorio.save(libro);
                System.out.println(libroSolicitado);
            } catch (LibroNoEncontradoException e) {
                System.out.println(e.getMessage());
                System.out.println("¿Deseas intentar de nuevo? (si/no)");
                String respuesta = lectura.nextLine();

                if (!respuesta.equalsIgnoreCase("si")) {
                    return; // Salir si el usuario no quiere reintentar
                }

            } catch (Exception e) {
                System.out.println("Ocurrió un error inesperado: " + e.getMessage());
                System.out.println("Reiniciando la aplicación...");
                // Aquí podrías llamar al método main o reiniciar la aplicación
                return;
            }
        }
    }

    //ImprimeListadeLibros
    private void imprimirListaLibros() {
        List<Libro> librosImpresos = repositorio.findAll();

        if (librosImpresos.isEmpty()) {
            System.out.println("No hay libros guardados en la base de datos.");
        } else {
            System.out.println("Lista De libros Guardados");
            librosImpresos.forEach(libro -> {
                String idiomasStr = libro.getIdioma() != null && !libro.getIdioma().isEmpty() ?
                        String.join(", ", libro.getIdioma()) : "No especificado";

                System.out.println(
                        "Titulo: " + libro.getTitulo() + "\n" +
                                "Autor: " + (libro.getAutor() != null ? libro.getAutor() : "No especificado") + "\n" +
                                "Idioma(s): " + idiomasStr + "\n" +  // Usamos la variable formateada aquí
                                "Numero De Descargas: " + libro.getNumeroDescargas() + "\n");
            });

        }

    }

    //BuscarAutores
    @Transactional
    private void buscarAutor() {
        System.out.println("Dame el nombre del Autor");
        var nombreDelAutor = lectura.nextLine();
        Optional<DatosAutor> datosAutorOpt = autorService.getDatosAutor(nombreDelAutor);

        datosAutorOpt.ifPresentOrElse(datosAutor -> {
            try {
                Autor autor = new Autor(datosAutor);
                repositorioAutor.save(autor);
                System.out.println(datosAutor);
            } catch (IllegalArgumentException e) {
                System.err.println("Error al crear autor: " + e.getMessage());
            }
        }, () -> System.out.println("No se pudo guardar el autor (no encontrado)"));
    }


    //Imprime Lista de Autores
    public void imprimirListaAutores(){
        List<Autor> autoresImpresos = repositorioAutor.findAll();

        if (autoresImpresos.isEmpty()) {
            System.out.println("No hay Autores guardados en la base de datos.");
        } else {
            System.out.println("Lista De Autores Guardados");
            autoresImpresos.forEach(autor -> System.out.println( "Nombre: " + (autor.getNombre() != null ? autor.getNombre() : "No especificado") + "\n" +
                    "Fecha de Nacimiento: " +
                    (autor.getFechaDeNacimiento() != null ? autor.getFechaDeNacimiento() : "Desconocida") + "\n" +
                    "Fecha de Fallecimiento: " +
                    (autor.getDeathYear() != null ? autor.getDeathYear() : "Desconocida") + "\n"
            ));
        }
    }


    public void autoresVivosEnPredeterminadoAño(){
        System.out.println("Digita el Periedo en años para desplegar los autores vivos en ese periodo");
        System.out.println("Año Inicial: ");
        int añoInicial = lectura.nextInt();
        lectura.nextLine();
        System.out.println("Año Final: ");
        int añoFinal = lectura.nextInt();
        lectura.nextLine();

        List<Autor> autoresVivos = autorService.encuentraAutoresVivosEnPeriodo(añoInicial,añoFinal);

        if (autoresVivos.isEmpty()){
            System.out.println("\n No se encontraron autores vivos en ese periodo");
        }else{
            System.out.println("\n Lista de Autores que vivieron en el periodo de "+ añoInicial+ "al "+ añoFinal);
            autoresVivos.forEach(autor -> {
                String estado = autor.getDeathYear() == null ?
                        "Aun vivo" : "Fallecido en" + autor.getDeathYear();

                System.out.println("Nombre: " + autor.getNombre() + "\n" +
                        "Nacimiento: " + autor.getFechaDeNacimiento() + "\n" +
                        "Estado: " + estado + "\n" +
                        "-----------------------------------------");
            });


        }

    }

    private void buscarLibrosPorIdioma() {
        try {
            System.out.println("En que idioma necesitas consultar Libros?");
            System.out.println("Tenemos idiomas Ingles y Español");
            System.out.println("Ingles : en. Español : es");
            String idiomaDelLibro = lectura.nextLine().toLowerCase();

            List<Libro> libros = libroService.listarLibrosPorIdiomas(idiomaDelLibro);
            long cantidad = libroService.contarLibrosPorIdioma(idiomaDelLibro);

            System.out.println("\n--- RESULTADOS ---");
            System.out.println("Total de libros en " +
                    (idiomaDelLibro.equals("es") ? "ESPAÑOL" : "INGLÉS") +
                    ": " + cantidad);

            System.out.println("\nLibros encontrados:");
            libros.forEach(libro -> {
                System.out.println("\nTítulo: " + libro.getTitulo());
                System.out.println("Idiomas: " + String.join(", ", libro.getIdioma()));
            });
        }catch (IllegalArgumentException e) {
            System.out.println("\nError: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("\nOcurrió un error inesperado: " + e.getMessage());
        }

    }


}

