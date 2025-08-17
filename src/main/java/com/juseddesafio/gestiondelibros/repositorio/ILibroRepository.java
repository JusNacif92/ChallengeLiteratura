package com.juseddesafio.gestiondelibros.repositorio;

import com.juseddesafio.gestiondelibros.model.Autor;
import com.juseddesafio.gestiondelibros.model.Libro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
@Repository
public interface ILibroRepository extends JpaRepository<Libro,Long> {
    Optional<Libro> findByTituloIgnoreCase (String nombreLibro);

    @Query("SELECT l FROM Libro l JOIN l.idioma i WHERE i = :idioma")
    List<Libro> findByIdioma(String idioma);
}
