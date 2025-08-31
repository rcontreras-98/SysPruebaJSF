/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ejemplo.bean;

import com.ejemplo.controller.PersonaController;
import com.ejemplo.controller.ProductoController;
import com.ejemplo.controller.VentaController;
import com.ejemplo.model.Persona;
import com.ejemplo.pojo.Producto;
import com.ejemplo.pojo.Venta;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Named;
import javax.enterprise.context.Dependent;
import org.omnifaces.cdi.ViewScoped;

/**
 *
 * @author rcontreras
 */
@Named(value = "ventasBean")
@ViewScoped
public class VentasBean implements Serializable{

    private VentaController ventaController;
    private PersonaController personaController;
    private ProductoController productoController;
    private List<Persona> listaPersona;
    private List<Producto> listaProducto;
    private List<Venta> listaVentas;
    
    public VentasBean() {
        this.ventaController = new VentaController();
        this.personaController = new PersonaController();
        this.productoController = new ProductoController();
        this.listaPersona = new ArrayList<>();
        this.listaProducto = new ArrayList<>();
        this.listaVentas = new ArrayList<>();
        
        listaPersona = personaController.listar();
        listaProducto = productoController.listar();
    }
    
    public void listar(){
        
    }

    public List<Persona> getListaPersona() {
        return listaPersona;
    }

    public void setListaPersona(List<Persona> listaPersona) {
        this.listaPersona = listaPersona;
    }

    public List<Producto> getListaProducto() {
        return listaProducto;
    }

    public void setListaProducto(List<Producto> listaProducto) {
        this.listaProducto = listaProducto;
    }
    
}
