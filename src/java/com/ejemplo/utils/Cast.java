/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ejemplo.utils;

import com.ejemplo.model.Persona;
import com.ejemplo.model.PersonaEntity;
import com.ejemplo.model.ProductoEntity;
import com.ejemplo.pojo.PersonaP;
import com.ejemplo.pojo.Producto;

/**
 *
 * @author rcontreras
 */
public class Cast {

    public static Persona fromPersonaEntity(PersonaEntity pe) {
        Persona p = new Persona();
        p.setIdPersona(pe.getId());
        p.setNombrePersona(pe.getNombre());
        p.setCorreo(pe.getCorreo());
        
        return p;
    }
    
    public static PersonaEntity toPersonaEntity(PersonaP personaPojo){
        PersonaEntity personaEntiy = new PersonaEntity();
        personaEntiy.setId(personaPojo.getId());
        personaEntiy.setNombre(personaPojo.getNombre());
        personaEntiy.setCorreo(personaPojo.getCorreo());
        return personaEntiy;
    }
    
    public static Producto fromProductoEntity(ProductoEntity p) {
        Producto pr = new Producto();
        pr.setIdProducto(p.getIdProducto());
        pr.setNombre(p.getNombre());
        pr.setPrecio(p.getPrecio());
        pr.setStock(p.getStock());
        
        return pr;
    }

    public static ProductoEntity toProdcutoEntity(Producto productoPojo){
        ProductoEntity productoEntity = new ProductoEntity();
        productoEntity.setIdProducto(productoPojo.getIdProducto());
        productoEntity.setNombre(productoPojo.getNombre());
        productoEntity.setPrecio(productoPojo.getPrecio());
        productoEntity.setStock(productoPojo.getStock());
        
         return productoEntity;
    }
    
}
