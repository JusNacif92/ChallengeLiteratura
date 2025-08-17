package com.juseddesafio.gestiondelibros.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;
@JsonIgnoreProperties(ignoreUnknown = true)

public record DatosLibros(@JsonAlias("id")Integer numeroID,
                          @JsonAlias("title") String titulo,
                          @JsonProperty("authors")List<DatosAutor>autor,
                          @JsonAlias("languages") List<String>idioma,
                          @JsonAlias("download_count")Double numeroDescargas) {
    public DatosLibros {
        autor = autor != null ? autor : List.of(); // Garantiza que nunca sea null
    }
}
