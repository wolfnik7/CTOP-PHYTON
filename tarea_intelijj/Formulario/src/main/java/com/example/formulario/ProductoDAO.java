package com.example.formulario;

import com.example.modelo.Producto;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.TypedQuery;
import java.util.List;

public class ProductoDAO {
    private static EntityManagerFactory emf = Persistence.createEntityManagerFactory("productos.odb");

    // Insertar un producto
    public boolean insertar(Producto producto) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(producto);
            em.getTransaction().commit();
            return true;
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
            return false;
        } finally {
            em.close();
        }
    }

    // Obtener todos los productos
    public List<Producto> obtenerTodos() {
        EntityManager em = emf.createEntityManager();
        try {
            TypedQuery<Producto> query = em.createQuery("SELECT p FROM Producto p", Producto.class);
            return query.getResultList();
        } finally {
            em.close();
        }
    }

    // Buscar un producto por código
    public Producto buscarPorCodigo(String codigo) {
        EntityManager em = emf.createEntityManager();
        try {
            TypedQuery<Producto> query = em.createQuery(
                    "SELECT p FROM Producto p WHERE p.codigo = :codigo", Producto.class);
            query.setParameter("codigo", codigo);
            List<Producto> resultados = query.getResultList();
            return resultados.isEmpty() ? null : resultados.get(0);
        } finally {
            em.close();
        }
    }

    // Eliminar un producto
    public boolean eliminar(String codigo) {
        EntityManager em = emf.createEntityManager();
        try {
            Producto producto = buscarPorCodigo(codigo);
            if (producto != null) {
                em.getTransaction().begin();
                Producto productoAEliminar = em.find(Producto.class, producto.getId());
                em.remove(productoAEliminar);
                em.getTransaction().commit();
                return true;
            }
            return false;
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
            return false;
        } finally {
            em.close();
        }
    }

    // Cerrar la conexión con la base de datos
    public static void cerrarConexion() {
        if (emf != null && emf.isOpen()) {
            emf.close();
        }
    }
}
}
