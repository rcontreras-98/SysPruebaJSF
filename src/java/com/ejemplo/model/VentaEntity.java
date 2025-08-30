/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ejemplo.model;

import java.util.Date;
import java.util.List;
import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

/**
 *
 * @author rcontreras
 */

@Entity 
@Table(name = "Venta")
public class VentaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idVenta;
    
    @ManyToOne
    @JoinColumn(name = "idPesona", referencedColumnName = "id") 
    private PersonaEntity idPersona;
    private Date fechaVenta;
    private double total;
    
    @OneToMany(mappedBy = "idVenta",
             cascade = CascadeType.ALL,   // <- clave
             orphanRemoval = true)
    private List<DetalleVentaEntity> listaDetalles;

    public int getIdVenta() {
        return idVenta;
    }

    public void setIdVenta(int idVenta) {
        this.idVenta = idVenta;
    }

    public PersonaEntity getIdPersona() {
        return idPersona;
    }

    public void setIdPersona(PersonaEntity idPersona) {
        this.idPersona = idPersona;
    }

    public Date getFechaVenta() {
        return fechaVenta;
    }

    public void setFechaVenta(Date fechaVenta) {
        this.fechaVenta = fechaVenta;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public List<DetalleVentaEntity> getListaDetalles() {
        return listaDetalles;
    }

    public void setListaDetalles(List<DetalleVentaEntity> listaDetalles) {
        this.listaDetalles = listaDetalles;
    }
    
}
