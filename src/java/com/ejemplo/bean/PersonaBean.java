/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ejemplo.bean;

import com.ejemplo.controller.PersonaController;
import com.ejemplo.model.Persona;
import java.io.Serializable;
import java.util.List;
import javax.annotation.PostConstruct;
import javax.enterprise.context.ApplicationScoped;
import javax.inject.Named;
import javax.enterprise.context.Dependent;
import javax.faces.application.FacesMessage;
import org.omnifaces.cdi.ViewScoped;
import org.primefaces.PrimeFaces;

/**
 *
 * @author rcontreras
 */
@Named(value = "personaBean")
@ViewScoped
public class PersonaBean implements Serializable {

    private String nombrePersona;
    private String correo;
    private Persona perSeleccionada;
    private List<Persona> personaList;

    @PostConstruct
    public void init() {
        listar();
        perSeleccionada = new Persona();
    }

    public String getNombrePersona() {
        return nombrePersona;
    }

    public void setNombrePersona(String nombrePersona) {
        this.nombrePersona = nombrePersona;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public List<Persona> getPersonaList() {
        return personaList;
    }

    public void setPersonaList(List<Persona> personaList) {
        this.personaList = personaList;
    }

    public Persona getPerSeleccionada() {
        return perSeleccionada;
    }

    public void setPerSeleccionada(Persona perSeleccionada) {
        this.perSeleccionada = perSeleccionada;
    }

    public void insertar() {
        Persona p = new Persona();

        p.setNombrePersona(this.nombrePersona);
        p.setCorreo(this.correo);

        PersonaController pc = new PersonaController();

        if (pc.insertar(p)) {
            FacesMessage message = new FacesMessage(
                    FacesMessage.SEVERITY_INFO,
                    "Éxito",
                    "El registro se guardó correctamente"
            );
            PrimeFaces.current().dialog().showMessageDynamic(message);
            //PrimeFaces.current().ajax().update("form:msg");
            listar();
        } else {
            FacesMessage message = new FacesMessage(
                    FacesMessage.SEVERITY_ERROR,
                    "Error",
                    "No se guardó"
            );
            PrimeFaces.current().dialog().showMessageDynamic(message);
        }
    }

    public void listar() {
        PersonaController pc = new PersonaController();
        this.personaList = pc.listar();
        System.out.println("" + personaList.toString());

    }

    public void actualizar() {
        PersonaController pc = new PersonaController();
       
        if (pc.actualizar(perSeleccionada)) {
            FacesMessage message = new FacesMessage(
                    FacesMessage.SEVERITY_INFO,
                    "Éxito",
                    "El registro se actualizó correctamente"
            );
            PrimeFaces.current().dialog().showMessageDynamic(message);
            //PrimeFaces.current().ajax().update("form:msg");
            listar();
        } else {
            FacesMessage message = new FacesMessage(
                    FacesMessage.SEVERITY_ERROR,
                    "Error",
                    "No se actualizó el registro"
            );
            PrimeFaces.current().dialog().showMessageDynamic(message);
        }
    }

    public void eliminar() {
        PersonaController pc = new PersonaController();
        if (perSeleccionada != null && perSeleccionada.getIdPersona() != 0) {
            pc.eliminar(perSeleccionada.getIdPersona());
            listar();
            perSeleccionada = new Persona();
        }
    }
}
