package com.javier_estrada.navidades.controller;

import com.javier_estrada.navidades.model.Usuario;
import com.javier_estrada.navidades.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;


public class UsuarioController {

    public Usuario login(String username, String passwordPlano) {
        String passwordCodificada = Usuario.codificar(passwordPlano);
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                            "from Usuario u where u.username = :username and u.password = :password and u.activo = true",
                            Usuario.class)
                    .setParameter("username", username)
                    .setParameter("password", passwordCodificada)
                    .uniqueResult();
        }
    }

    public boolean insertarUsuario(Usuario usuario) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.persist(usuario);
            session.flush();
            transaction.commit();
            return true;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            return false;
        }
    }

    public boolean actualizarUsuario(Usuario usuario) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.merge(usuario);
            transaction.commit();
            return true;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            return false;
        }
    }


    public Usuario seleccionarUsuario(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Usuario.class, id);
        }
    }

    public List<Usuario> listarUsuarios() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from Usuario order by id", Usuario.class).list();
        }
    }

    public boolean borrarUsuario(Long id) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            Usuario usuario = session.get(Usuario.class, id);
            if (usuario != null) {
                session.remove(usuario);
            }
            transaction.commit();
            return true;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            return false;
        }
    }

    public String recuperarPassword(String usernameOEmail) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Usuario usuario = session.createQuery(
                            "from Usuario u where u.username = :dato or u.email = :dato",
                            Usuario.class)
                    .setParameter("dato", usernameOEmail)
                    .uniqueResult();

            if (usuario == null) {
                return null;
            }

            String temporal = "Temp1234";
            transaction = session.beginTransaction();
            usuario.setPassword(temporal);
            session.merge(usuario);
            transaction.commit();
            return temporal;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            return null;
        }
    }
}