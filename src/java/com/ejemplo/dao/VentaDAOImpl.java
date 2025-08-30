/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ejemplo.dao;

import com.ejemplo.model.VentaEntity;
import java.util.List;
import javax.persistence.EntityManager;

public class VentaDAOImpl implements IVentaDAO {

    private final EntityManager em;

    public VentaDAOImpl(EntityManager em) {
        this.em = em;
    }

    @Override
    public boolean insertar(VentaEntity venta) {
        try {
            this.em.getTransaction().begin();
            this.em.persist(venta);
            this.em.getTransaction().commit();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            this.em.getTransaction().rollback();
            return false;
        }
    }

    @Override
    public boolean actualizar(VentaEntity venta) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public boolean eliminar(VentaEntity venta) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public List<VentaEntity> listar() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

}
