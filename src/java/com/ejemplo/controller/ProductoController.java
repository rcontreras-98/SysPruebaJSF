/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ejemplo.controller;

import com.ejemplo.dao.IProductoDAO;
import com.ejemplo.dao.ProductoDAOImpl;
import com.ejemplo.model.ProductoEntity;
import com.ejemplo.pojo.Producto;
import com.ejemplo.utils.JPAUtils;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author rcontreras
 */
public class ProductoController {
    private final IProductoDAO daoProducto;

    public ProductoController() {
        this.daoProducto = new ProductoDAOImpl(JPAUtils.getEntityManager());
    }
    
    public List<Producto> listar(){
        List<ProductoEntity> lista = daoProducto.listar();
        List<Producto> listaProducto = new ArrayList<>();
        for(ProductoEntity pe:lista){
            Producto p = new Producto();
            p.setIdProducto(pe.getIdProducto());
            p.setNombre(pe.getNombre());
            p.setPrecio(pe.getPrecio());
            p.setStock(pe.getStock());
            
            listaProducto.add(p);
        }
        
        return listaProducto;
    }
    
    public boolean insertar(String nombre, Double precio, Integer stock){
        return daoProducto.insertar(nombre, precio, stock);
    }
    
    public boolean actualizar(Integer id, String nuevoNombre, Double nuevoPrecio, Integer nuevoStock){
        return  daoProducto.actualizar(id, nuevoNombre, nuevoPrecio, nuevoStock);
    }
    
    public boolean eliminar(Integer id){
        return  daoProducto.eliminar(id);
    }
}
