/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ejemplo.controller;

import com.ejemplo.dao.IPersonaDAO;
import com.ejemplo.dao.PersonaDAOImpl;
import com.ejemplo.model.Persona;
import com.ejemplo.model.PersonaEntity;
import com.ejemplo.pojo.Producto;
import com.ejemplo.utils.Cast;
import com.ejemplo.utils.JPAUtils;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author rcontreras
 */
public class PersonaController {
    private Persona persona;
    private IPersonaDAO daoPersona;
    private List<Producto> productoList;
    
    public PersonaController(){
        this.persona = new Persona();
        this.daoPersona = new PersonaDAOImpl(JPAUtils.getEntityManager());
        this.productoList = new ArrayList<>();
    }
    
    public boolean insertar(Persona p){
        return p.insertar(p);
    }
    
    public List<Persona> listar(){
        return persona.listar();
    }
    
    public List<Persona> listarPersona(){
        List<PersonaEntity> listaPersonas = daoPersona.listar();
        List<Persona> lista = new ArrayList<>();
        for(PersonaEntity p:listaPersonas){
            lista.add(Cast.fromPersonaEntity(p));
        }
        
        return lista;
    }
    
    public boolean actualizar(Persona p){
        return  p.actualizar(p);
    }
    
    public int eliminar(int id){
        Persona p = new Persona();
        return p.eliminar(id);
    }
}
