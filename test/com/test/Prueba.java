/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.test;

import com.ejemplo.controller.PersonaController;
import com.ejemplo.controller.VentaController;
import com.ejemplo.model.Persona;
import com.ejemplo.pojo.DetalleVenta;
import com.ejemplo.pojo.Producto;
import com.ejemplo.pojo.Venta;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 *
 * @author rcontreras
 */
public class Prueba {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        try {
            /*
            Venta ve = new Venta();
            Persona pe = new Persona();
            pe.setIdPersona(1006);
            pe.setNombrePersona("Rocio Contreras");
            pe.setCorreo("rcontreras@itca.edu.sv");
            
            ve.setIdPersona(pe);
            ve.setFechaVenta(new Date());
            ve.setTotal(775.50);
            List<DetalleVenta> lista = new ArrayList<>();

            Producto proE = new Producto();
            proE.setIdProducto(1);
            proE.setNombre("Laptop HP 15\"");
            proE.setPrecio(750.00);
            proE.setStock(10);
            
            DetalleVenta detalleV = new DetalleVenta();
            detalleV.setIdProducto(proE);
            detalleV.setCantidad(1);
            detalleV.setSubtotal(750.00);
            
            Producto proE2 = new Producto();
            proE2.setIdProducto(2);
            proE2.setNombre("Mouse Inalámbrico Logitech");
            proE2.setPrecio(25.50);
            proE2.setStock(50);
            
            DetalleVenta detalleV2 = new DetalleVenta();
            detalleV2.setIdProducto(proE2);
            detalleV2.setCantidad(1);
            detalleV2.setSubtotal(25.50);

            lista.add(detalleV);
            lista.add(detalleV2);

            ve.setListaDetalle(lista);

            //VentaController vc = new VentaController();
            
            PersonaController pc = new PersonaController();

            if (vc.insertar(ve)) {
                System.out.println("Se inerto");
            } else {
                System.out.println("No se inserto");
            }*/

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
