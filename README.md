
## Challenge Literatura

### Description

This project was designed to test the knowledge acquired within the SpringBoot courses
## Badges


![Project Finish](https://img.shields.io/badge/DataBase-green.svg)
![GPLv3 License](https://img.shields.io/badge/CRUD-SPRINGBOOT-red.svg)
![AGPL License](https://img.shields.io/badge/JAVA-blue.svg)
![AGPL License](https://img.shields.io/badge/POSTMAN-orange.svg)
![AGPL License](https://img.shields.io/badge/POSTGRESQL-purple.svg)


## Project Structure

````
gestiondelibros
 ┣ src
 ┃ ┣ main
 ┃ ┃ ┣ java/com/juseddesafio/gestiondelibros
 ┃ ┃ ┃ ┣ controller   
 ┃ ┃ ┃ ┣ model        # Entidades (Libro, etc.)
 ┃ ┃ ┃ ┣ repository   # Repositorios JPA
 ┃ ┃ ┃ ┗ service      # Lógica de negocio
 ┃ ┃ ┗ resources
 ┃ ┃   ┗ application.properties
 ┣ pom.xml

 `````




## Index

- Building a HTTP request
- Verifying request in JSON format
- Converting Data
- Interacting with the user
- Books Consult
- Authors Consult
- List of Authors alive
- Listing Books in an specific language

## Project

#### Building a HTTP request
```bash
public class ConsumoAPI {
    public String obtenerDatos(String url) {
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .build();
        HttpResponse<String> response = null;
        try {
            response = client
                    .send(request, HttpResponse.BodyHandlers.ofString());
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        String json = response.body();
        return json;
    }
```

#### Verifying request in JSON format
```bash
<dependency>
			<groupId>com.fasterxml.jackson.core</groupId>
			<artifactId>jackson-databind</artifactId>
			<version>2.19.1</version>
		</dependency>
```

#### Converting Data
```bash
package com.juseddesafio.gestiondelibros.service;

public interface IConvertirDatos {

    <T> T obtenerDatos (String json, Class <T> clase);
}
```

#### Interacting with the user
```bash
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
```

#### Books Consult
```bash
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
```

#### Authors Consult
```bash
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
```

#### List of Authors alive
```bash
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
```

#### Listing Books in an specific language
```bash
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
```
