/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ejemplo.dao;

import com.ejemplo.model.DepartamentoEntity;
import java.util.List;

/**
 *
 * @author rcontreras
 */
public interface IDepartamentoDAO {
    public boolean insertar(String nombreDep);
    public boolean actualizar(Integer id, String nuevoNombre);
    public boolean eliminar(Integer id);
    public List<DepartamentoEntity> listar();
    
}
