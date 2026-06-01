package com.javier_estrada.navidades.controller;

import com.javier_estrada.navidades.model.Producto;
import com.javier_estrada.navidades.util.HibernateUtil;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class ProductoController {

    public boolean insertarProducto(Producto producto) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.persist(producto);
            transaction.commit();
            return true;
        } catch (Exception exception) {
            if (transaction != null) {
                transaction.rollback();
            }
            return false;
        }
    }

    public boolean actualizarProducto(Producto producto) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.merge(producto);
            transaction.commit();
            return true;
        } catch (Exception exception) {
            if (transaction != null) {
                transaction.rollback();
            }
            return false;
        }
    }

    public Producto seleccionarProducto(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Producto.class, id);
        }
    }

    public List<Producto> listarProductos() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from Producto order by id", Producto.class).list();
        }
    }

    public boolean borrarProducto(Long id) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            Producto producto = session.get(Producto.class, id);
            if (producto != null) {
                session.remove(producto);
            }
            transaction.commit();
            return true;
        } catch (Exception exception) {
            if (transaction != null) {
                transaction.rollback();
            }
            return false;
        }
    }

    public long contarProductosActivos() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Long cantidad = session.createQuery("select count(p) from Producto p where p.activo = true", Long.class).uniqueResult();
            return cantidad == null ? 0L : cantidad;
        }
    }
}