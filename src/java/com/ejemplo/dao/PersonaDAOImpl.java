/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ejemplo.dao;

import com.ejemplo.model.PersonaEntity;
import java.util.List;
import javax.persistence.EntityManager;


public class PersonaDAOImpl implements IPersonaDAO {
    
    private EntityManager em;

    public PersonaDAOImpl(EntityManager em) {
        this.em = em;
    }

    @Override
    public boolean insertar(PersonaEntity persona) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public boolean actualizar(PersonaEntity persona) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public boolean eliminar(PersonaEntity persona) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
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
    
}
