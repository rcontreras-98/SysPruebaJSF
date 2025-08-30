/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ejemplo.dao;

import com.ejemplo.model.VentaEntity;
import java.util.List;

/**
 *
 * @author rcontreras
 */
public interface IVentaDAO {
    public boolean insertar(VentaEntity venta);
    public boolean actualizar(VentaEntity venta);
    public boolean eliminar(VentaEntity venta);
    public List<VentaEntity> listar();
}
