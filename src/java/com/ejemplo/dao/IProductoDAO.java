/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ejemplo.dao;

import com.ejemplo.model.ProductoEntity;
import java.util.List;

/**
 *
 * @author rcontreras
 */
public interface IProductoDAO {
    public boolean insertar(String nombre, Double precio, Integer stock);
    public boolean actualizar(Integer id, String nombre, Double precio, Integer stock);
    public boolean eliminar(Integer id);
    public List<ProductoEntity> listar();
}
