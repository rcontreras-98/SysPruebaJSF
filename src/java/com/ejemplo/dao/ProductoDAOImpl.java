/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ejemplo.dao;

import com.ejemplo.model.ProductoEntity;
import com.ejemplo.pojo.Producto;
import com.ejemplo.utils.Cast;
import java.util.List;
import javax.persistence.EntityManager;

public class ProductoDAOImpl implements IProductoDAO {

    private EntityManager em;

    public ProductoDAOImpl(EntityManager em) {
        this.em = em;
    }

    @Override
    public boolean insertar(String nombre, Double precio, Integer stock) {
        try {
            this.em.getTransaction().begin();
            this.em.persist(new ProductoEntity(nombre, precio, stock));
            this.em.getTransaction().commit();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            this.em.getTransaction().rollback();
            return false;
        }
    }

    @Override
    public boolean actualizar(Integer id, String nombre, Double precio, Integer stock) {
        try {
            em.getTransaction().begin();
            ProductoEntity p = em.find(ProductoEntity.class, id);
            if (p != null) {
                Producto producto = new Producto(id, nombre, precio, stock);
                ProductoEntity productoActualizado = Cast.toProdcutoEntity(producto);
                em.merge(productoActualizado);
                em.getTransaction().commit();
                return true;
            } else {
                em.getTransaction().rollback();
                return false;
            }
        } catch (Exception e) {
            e.printStackTrace();
            em.getTransaction().rollback();
            return false;
        }
    }

    @Override
    public boolean eliminar(Integer id) {
        try {
            em.getTransaction().begin();
            ProductoEntity p = em.find(ProductoEntity.class, id);
            if (p != null) {
                em.remove(p);
                em.getTransaction().commit();
                return true;
            } else {
                em.getTransaction().rollback();
                return false;
            }
        } catch (Exception e) {
            e.printStackTrace();
            em.getTransaction().rollback();
            return false;
        }
    }

    @Override
    public List<ProductoEntity> listar() {
        try {
            return em.createQuery(
                    "SELECT p FROM ProductoEntity p ORDER BY p.id",
                    ProductoEntity.class
            ).getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

}
