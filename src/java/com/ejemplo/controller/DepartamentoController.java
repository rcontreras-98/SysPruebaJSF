/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ejemplo.controller;

import com.ejemplo.dao.DepartamentoDAOImpl;
import com.ejemplo.dao.IDepartamentoDAO;
import com.ejemplo.model.DepartamentoEntity;
import com.ejemplo.utils.JPAUtils;
import java.util.List;
import javax.persistence.EntityManager;

/**
 *
 * @author rcontreras
 */
public class DepartamentoController {
    
    private final IDepartamentoDAO dao;

    public DepartamentoController() {
        this.dao = new DepartamentoDAOImpl(JPAUtils.getEntityManager());
    }
    
    public boolean insertar(String nombreDep){
        return this.dao.insertar(nombreDep);
    }
    
    public List<DepartamentoEntity> listar(){
        return this.dao.listar();
    }
    
    public boolean actualizar(Integer id, String nuevoNombre){
        return this.dao.actualizar(id, nuevoNombre);
    }
    
    public boolean eliminar(Integer id){
        return this.dao.eliminar(id);
    }
}
