/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ejemplo.dao;

import com.ejemplo.model.DetalleVentaEntity;
import java.util.List;

/**
 *
 * @author rcontreras
 */
public interface IDetalleVentaDAO {
    public boolean insertar(DetalleVentaEntity detalle);
    public boolean actualizar(DetalleVentaEntity detalle);
    public boolean eliminar(DetalleVentaEntity detalle);
    public List<DetalleVentaEntity> listar();
}
