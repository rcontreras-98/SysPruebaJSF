/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ejemplo.bean;

import com.ejemplo.controller.DepartamentoController;
import com.ejemplo.model.DepartamentoEntity;
import java.io.Serializable;
import java.util.List;
import javax.annotation.PostConstruct;
import javax.inject.Named;
import javax.enterprise.context.Dependent;
import javax.faces.application.FacesMessage;
import org.omnifaces.cdi.ViewScoped;
import org.primefaces.PrimeFaces;

/**
 *
 * @author rcontreras
 */
@Named(value = "departamentoBean")
@ViewScoped
public class DepartamentoBean implements Serializable {

    private String nombreDep;
    private int id;
    private List<DepartamentoEntity> listaDep;

    @PostConstruct
    public void init() {
        listar();
    }

    public DepartamentoBean() {
    }

    public void insertar() {
        DepartamentoController dc = new DepartamentoController();

        if (dc.insertar(this.nombreDep)) {
            FacesMessage message = new FacesMessage(
                    FacesMessage.SEVERITY_INFO,
                    "Éxito",
                    "El registro se insertó correctamente"
            );
            PrimeFaces.current().dialog().showMessageDynamic(message);
            //PrimeFaces.current().ajax().update("form:msg");
            listar();
        } else {
            FacesMessage message = new FacesMessage(
                    FacesMessage.SEVERITY_ERROR,
                    "Error",
                    "No se insertó el registro"
            );
            PrimeFaces.current().dialog().showMessageDynamic(message);
        }
    }

    public void actualizar() {
        DepartamentoController dc = new DepartamentoController();

        if (dc.actualizar(this.id, this.nombreDep)) {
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
        DepartamentoController dc = new DepartamentoController();

        if (dc.eliminar(this.id)) {
            FacesMessage message = new FacesMessage(
                    FacesMessage.SEVERITY_INFO,
                    "Éxito",
                    "El registro se eliminó correctamente"
            );
            PrimeFaces.current().dialog().showMessageDynamic(message);
            //PrimeFaces.current().ajax().update("form:msg");
            listar();
        } else {
            FacesMessage message = new FacesMessage(
                    FacesMessage.SEVERITY_ERROR,
                    "Error",
                    "No se eliminó el registro"
            );
            PrimeFaces.current().dialog().showMessageDynamic(message);
        }
    }

    public void listar() {
        DepartamentoController dc = new DepartamentoController();

        this.listaDep = dc.listar();
    }

    public String getNombreDep() {
        return nombreDep;
    }

    public void setNombreDep(String nombreDep) {
        this.nombreDep = nombreDep;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public List<DepartamentoEntity> getListaDep() {
        return listaDep;
    }

    public void setListaDep(List<DepartamentoEntity> listaDep) {
        this.listaDep = listaDep;
    }

}
