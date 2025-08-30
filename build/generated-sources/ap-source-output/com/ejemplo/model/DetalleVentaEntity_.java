package com.ejemplo.model;

import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(DetalleVentaEntity.class)
public abstract class DetalleVentaEntity_ {

	public static volatile SingularAttribute<DetalleVentaEntity, Double> subtotal;
	public static volatile SingularAttribute<DetalleVentaEntity, Integer> idDetalleVenta;
	public static volatile SingularAttribute<DetalleVentaEntity, ProductoEntity> idProducto;
	public static volatile SingularAttribute<DetalleVentaEntity, Integer> cantidad;
	public static volatile SingularAttribute<DetalleVentaEntity, VentaEntity> idVenta;

}

