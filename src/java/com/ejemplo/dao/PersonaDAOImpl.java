/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ejemplo.dao;

import com.ejemplo.model.PersonaEntity;
import com.ejemplo.pojo.PersonaP;
import com.ejemplo.utils.Cast;
import java.util.List;
import javax.persistence.EntityManager;


public class PersonaDAOImpl implements IPersonaDAO {
    
    private EntityManager em;

    public PersonaDAOImpl(EntityManager em) {
        this.em = em;
    }

    @Override
    public boolean insertar(String nombre, String correo) {
        try {
            em.getTransaction().begin();
            em.persist(new PersonaEntity(nombre, correo));
            em.getTransaction().commit();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            em.getTransaction().rollback();
            return false;
        }
    }

    @Override
    public boolean actualizar(Integer id, String nombre, String correo) {
        try {
            em.getTransaction().begin();
            PersonaEntity pe = em.find(PersonaEntity.class, id);
            if (pe != null) {
                PersonaP personaPojo = new PersonaP(id, nombre, correo);
                PersonaEntity personaActualizada = Cast.toPersonaEntity(personaPojo);
                em.merge(personaActualizada);
                em.getTransaction().commit();
                return true;
            } else {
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
            PersonaEntity p = em.find(PersonaEntity.class, id);
            if (p != null) {
                em.remove(p);
                em.getTransaction().commit();
                return true;
            } else {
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
    public List<PersonaEntity> listar() {
        try {
            return em.createQuery(
                    "SELECT p FROM PersonaEntity p ORDER BY p.nombre",
                    PersonaEntity.class
            ).getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    @Override
    public PersonaEntity filtrarPorId(Integer id){
        try {
            return em.find(PersonaEntity.class, id);
        } catch (Exception e) {
            return null;
        }
    }
    
}
