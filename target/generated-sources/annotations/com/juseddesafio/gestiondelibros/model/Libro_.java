package com.juseddesafio.gestiondelibros.model;

import jakarta.persistence.metamodel.ListAttribute;
import jakarta.persistence.metamodel.SingularAttribute;
import jakarta.persistence.metamodel.StaticMetamodel;
import javax.annotation.processing.Generated;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(Libro.class)
public abstract class Libro_ {

	public static volatile SingularAttribute<Libro, Integer> numeroID;
	public static volatile SingularAttribute<Libro, String> titulo;
	public static volatile SingularAttribute<Libro, Double> numeroDescargas;
	public static volatile ListAttribute<Libro, String> idioma;
	public static volatile SingularAttribute<Libro, Long> id;
	public static volatile SingularAttribute<Libro, String> autor;

	public static final String NUMERO_ID = "numeroID";
	public static final String TITULO = "titulo";
	public static final String NUMERO_DESCARGAS = "numeroDescargas";
	public static final String IDIOMA = "idioma";
	public static final String ID = "id";
	public static final String AUTOR = "autor";

}

