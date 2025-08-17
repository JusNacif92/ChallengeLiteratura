package com.juseddesafio.gestiondelibros.repositorio;

import com.juseddesafio.gestiondelibros.model.Autor;
import com.juseddesafio.gestiondelibros.model.Libro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
@Repository
public interface IAutorRepository extends JpaRepository<Autor,Long> {
    Optional<Autor> findByNombre(String nombre);
    boolean existsByNombre(String nombre);

    //Metodo Base
    List<Autor> findByFechaDeNacimientoLessThanEqual(Integer año);

    //Metodo para autores fallecidos despueds de cierto año
    List<Autor> findByDeathYearGreaterThanEqual(Integer año);

    // Metodo para autores aun vivos
    List<Autor> findByDeathYearIsNull();
}
