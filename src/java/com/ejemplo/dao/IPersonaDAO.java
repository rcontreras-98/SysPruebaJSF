/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ejemplo.dao;

import com.ejemplo.model.PersonaEntity;
import java.util.List;

/**
 *
 * @author rcontreras
 */
public interface IPersonaDAO {
    public boolean insertar(PersonaEntity persona);
    public boolean actualizar(PersonaEntity persona);
    public boolean eliminar(PersonaEntity persona);
    public List<PersonaEntity> listar();
}
