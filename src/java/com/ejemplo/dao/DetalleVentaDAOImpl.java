/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ejemplo.dao;

import com.ejemplo.model.DetalleVentaEntity;
import java.util.List;
import javax.persistence.EntityManager;

public class DetalleVentaDAOImpl implements IDetalleVentaDAO {

    
    private final EntityManager em;

    public DetalleVentaDAOImpl(EntityManager em) {
        this.em = em;
    }
    
    @Override
    public boolean insertar(DetalleVentaEntity detalle) {
        try {
            this.em.getTransaction().begin();
            this.em.persist(detalle);
            this.em.getTransaction().commit();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            this.em.getTransaction().rollback();
            return false;
        }
    }

    @Override
    public boolean actualizar(DetalleVentaEntity detalle) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public boolean eliminar(DetalleVentaEntity detalle) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public List<DetalleVentaEntity> listar() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

}
