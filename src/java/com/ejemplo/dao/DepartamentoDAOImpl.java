/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ejemplo.dao;

import com.ejemplo.model.DepartamentoEntity;
import java.util.List;
import javax.persistence.EntityManager;

public class DepartamentoDAOImpl implements IDepartamentoDAO {

    private final EntityManager em;

    public DepartamentoDAOImpl(EntityManager em) {
        this.em = em;
    }

    @Override
    public boolean insertar(String nombreDep) {
        try {
            this.em.getTransaction().begin();
            this.em.persist(new DepartamentoEntity(nombreDep));
            this.em.getTransaction().commit();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            this.em.getTransaction().rollback();
            return false;
        }
    }

    @Override
    public boolean actualizar(Integer id, String nuevoNombre) {
        try {
            this.em.getTransaction().begin();
            DepartamentoEntity dep = em.find(DepartamentoEntity.class, id);
            if(dep != null){
                dep.setNombre(nuevoNombre);
                em.merge(dep);
                em.getTransaction().commit();
                return true;
            }else{
                em.getTransaction().rollback();
                return false;
            }
        } catch (Exception e) {
            e.printStackTrace();
            em.getTransaction().rollback();
            return false;
        }
    }

    @Override
    public boolean eliminar(Integer id) {
        try {
            em.getTransaction().begin();
            DepartamentoEntity dep = em.find(DepartamentoEntity.class, id);
            if(dep != null){
                em.remove(dep);
                em.getTransaction().commit();
                return true;
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            em.getTransaction().rollback();
            return false;
        }
    }

    @Override
    public List<DepartamentoEntity> listar() {
        try{
            return em.createQuery(
                    "SELECT d FROM DepartamentoEntity d ORDER BY d.idDepartamento", 
                    DepartamentoEntity.class).getResultList();
        }catch(Exception e){
            e.printStackTrace();
            this.em.getTransaction().rollback();
            return null;
        }
    }

}
