/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ejemplo.model;

import com.ejemplo.utils.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author rcontreras
 */
public class Persona {

    Conexion cx = new Conexion();

    private int idPersona;
    private String nombrePersona;
    private String correo;

    public Persona() {

    }

    public int getIdPersona() {
        return idPersona;
    }

    public void setIdPersona(int idPersona) {
        this.idPersona = idPersona;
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

    public boolean insertar(Persona p) {
        Connection gcx = cx.getConexion();
        try {
            PreparedStatement ps = gcx.prepareStatement("INSERT INTO Persona VALUES(?, ?)");
            ps.setString(1, p.nombrePersona);
            ps.setString(2, p.correo);

            int filasAfectadas = ps.executeUpdate();
            cx.cerrarConexion(gcx);

            return filasAfectadas > 0;
        } catch (Exception e) {
            e.printStackTrace();
            cx.cerrarConexion(gcx);
            return false;
        }

    }

    public List<Persona> listar() {
        Connection gcx = cx.getConexion();

        try {
            PreparedStatement ps = gcx.prepareStatement("SELECT id, correo, nombre FROM dbo.Persona");
            ResultSet rs = ps.executeQuery();

            List<Persona> listaPersona = new ArrayList<>();

            while (rs.next()) {
                Persona p = new Persona();
                p.setIdPersona(rs.getInt("id"));
                p.setNombrePersona(rs.getString("nombre"));
                p.setCorreo(rs.getString("correo"));
                listaPersona.add(p);
            }

            System.out.println("Lista: " + listaPersona.size());
            cx.cerrarConexion(gcx);

            return listaPersona;
        } catch (Exception e) {
            e.printStackTrace();
            cx.cerrarConexion(gcx);

            return null;
        }
    }

    public boolean actualizar(Persona p) {
        Connection gcx = cx.getConexion();
        try {
            PreparedStatement ps = gcx.prepareStatement("UPDATE dbo.Persona SET nombre=?, correo=? WHERE id=?");
            ps.setString(1, p.getNombrePersona());
            ps.setString(2, p.getCorreo());
            ps.setInt(3, p.getIdPersona());

            int filas = ps.executeUpdate();

            cx.cerrarConexion(gcx);

            return filas > 0;
        } catch (Exception e) {
            e.printStackTrace();
            cx.cerrarConexion(gcx);

            return false;
        }
    }
    
    public int eliminar(int id){
        Connection gcx = cx.getConexion();
        try {
            
            PreparedStatement ps = gcx.prepareStatement("DELETE FROM Persona WHERE id = ?");
            ps.setInt(1, id);
            
            int fila = ps.executeUpdate();
            
            cx.cerrarConexion(gcx);
            
            return fila;
        } catch (Exception e) {
            e.printStackTrace();
            cx.cerrarConexion(gcx);
            return 0;
        }
    }
}
