package com.juseddesafio.gestiondelibros.model;

import jakarta.persistence.metamodel.SingularAttribute;
import jakarta.persistence.metamodel.StaticMetamodel;
import javax.annotation.processing.Generated;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(Autor.class)
public abstract class Autor_ {

	public static volatile SingularAttribute<Autor, Integer> fechaDeNacimiento;
	public static volatile SingularAttribute<Autor, Integer> deathYear;
	public static volatile SingularAttribute<Autor, Long> id;
	public static volatile SingularAttribute<Autor, String> nombre;

	public static final String FECHA_DE_NACIMIENTO = "fechaDeNacimiento";
	public static final String DEATH_YEAR = "deathYear";
	public static final String ID = "id";
	public static final String NOMBRE = "nombre";

}

