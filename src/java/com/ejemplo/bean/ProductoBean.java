/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ejemplo.bean;

import com.ejemplo.controller.ProductoController;
import com.ejemplo.pojo.Producto;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Named;
import javax.enterprise.context.Dependent;
import javax.faces.application.FacesMessage;
import org.omnifaces.cdi.ViewScoped;
import org.primefaces.PrimeFaces;

/**
 *
 * @author rcontreras
 */
@Named(value = "productoBean")
@ViewScoped
public class ProductoBean implements Serializable {

    private ProductoController productoController;
    private int id;
    private String nombre;
    private double precio;
    private int stock;
    private List<Producto> listaProductos;

    public ProductoBean() {
        this.productoController = new ProductoController();
        listaProductos = new ArrayList<>();

        listaProductos = productoController.listar();
    }
    
    public void listar() {
        this.listaProductos = productoController.listar();
    }

    public void insertar() {
        if (productoController.insertar(this.nombre, this.precio, this.stock)) {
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
                    "No se eliminó el registro"
            );
            PrimeFaces.current().dialog().showMessageDynamic(message);
        }
    }

    public void actualizar() {
        if (productoController.actualizar(this.id, this.nombre, this.precio, this.stock)) {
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
        if (productoController.eliminar(id)) {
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

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public List<Producto> getListaProductos() {
        return listaProductos;
    }

    public void setListaProductos(List<Producto> listaProductos) {
        this.listaProductos = listaProductos;
    }

}
