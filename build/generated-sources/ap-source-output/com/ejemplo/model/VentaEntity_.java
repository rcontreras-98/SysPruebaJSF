package com.ejemplo.model;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(VentaEntity.class)
public abstract class VentaEntity_ {

	public static volatile SingularAttribute<VentaEntity, Double> total;
	public static volatile ListAttribute<VentaEntity, DetalleVentaEntity> listaDetalles;
	public static volatile SingularAttribute<VentaEntity, PersonaEntity> idPersona;
	public static volatile SingularAttribute<VentaEntity, Integer> idVenta;
	public static volatile SingularAttribute<VentaEntity, Date> fechaVenta;

}

