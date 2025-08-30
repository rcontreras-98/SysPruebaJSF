/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ejemplo.controller;

import com.ejemplo.dao.DetalleVentaDAOImpl;
import com.ejemplo.dao.IDetalleVentaDAO;
import com.ejemplo.dao.IVentaDAO;
import com.ejemplo.dao.VentaDAOImpl;
import com.ejemplo.model.DetalleVentaEntity;
import com.ejemplo.model.PersonaEntity;
import com.ejemplo.model.ProductoEntity;
import com.ejemplo.model.VentaEntity;
import com.ejemplo.pojo.DetalleVenta;
import com.ejemplo.pojo.Venta;
import com.ejemplo.utils.JPAUtils;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author rcontreras
 */
public class VentaController {
    
    private final IVentaDAO dao;
    private final IDetalleVentaDAO daoDetalle;

    public VentaController() {
        this.dao = new VentaDAOImpl(JPAUtils.getEntityManager());
        this.daoDetalle = new DetalleVentaDAOImpl(JPAUtils.getEntityManager());
    }
    
    public boolean insertar(Venta v){
        
        PersonaEntity pe = new PersonaEntity();
        pe.setId(v.getIdPersona().getIdPersona());
        pe.setNombre(v.getIdPersona().getNombrePersona());
        pe.setCorreo(v.getIdPersona().getCorreo());
        
        VentaEntity ve = new VentaEntity();
        ve.setIdPersona(pe);
        ve.setFechaVenta(v.getFechaVenta());
        ve.setTotal(v.getTotal());
        
        dao.insertar(ve);
        
        //List<DetalleVentaEntity> lista = new ArrayList<>();
        for(DetalleVenta dv:v.getListaDetalle()){
            ProductoEntity proE = new ProductoEntity();
            proE.setIdProducto(dv.getIdProducto().getIdProducto());
            proE.setNombre(dv.getIdProducto().getNombre());
            proE.setPrecio(dv.getIdProducto().getPrecio());
            proE.setStock(dv.getIdProducto().getStock());
            
            DetalleVentaEntity detalleV = new DetalleVentaEntity();
            detalleV.setIdVenta(ve);
            detalleV.setIdProducto(proE);
            detalleV.setCantidad(dv.getCantidad());
            detalleV.setSubtotal(dv.getSubtotal());
            
            this.daoDetalle.insertar(detalleV);
            //lista.add(detalleV);
        }
        //ve.setListaDetalles(lista);
        
        return true;
    }
}
