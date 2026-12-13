package es.aula.sakila.datos;

import es.aula.sakila.datos.Datos.*;
import es.aula.sakila.modelo.Categoria;
import es.aula.sakila.modelo.Pelicula;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class CatalogoHibernate implements Catalogo {

    private final EntityManagerFactory emf;

    public CatalogoHibernate(EntityManagerFactory emf) {
        this.emf = emf;
    }

    // =========================================================================
    // TODO 1: Listar categorías ordenadas por nombre e ID
    // =========================================================================
    @Override
    public List<Opcion> listarCategorias() {
        EntityManager em = emf.createEntityManager();
        try {
            String hql = "SELECT c FROM Categoria c ORDER BY c.nombre ASC, c.id ASC";
            List<Categoria> categorias = em.createQuery(hql, Categoria.class).getResultList();

            List<Opcion> opciones = new ArrayList<>();
            for (Categoria c : categorias) {
                opciones.add(new Opcion(c.getId(), c.getNombre()));
            }
            return opciones;
        } finally {
            em.close();
        }
    }

    // =========================================================================
    // TODO 2: Buscar películas (todas o filtradas por categoría)
    // =========================================================================
    @Override
    public List<Fila> buscar(Integer categoriaId) {
        EntityManager em = emf.createEntityManager();
        try {
            List<Pelicula> peliculas;

            if (categoriaId == null) {
                // Caso 1: "Todas" -> Traemos película + idioma de golpe con JOIN FETCH
                String hql = "SELECT p FROM Pelicula p " +
                        "JOIN FETCH p.idioma " +
                        "ORDER BY p.titulo ASC, p.id ASC";
                peliculas = em.createQuery(hql, Pelicula.class).getResultList();
            } else {
                // Caso 2: Filtrada por categoría -> DISTINCT evita duplicados, :catId evita
                // inyección
                String hql = "SELECT DISTINCT p FROM Pelicula p " +
                        "JOIN FETCH p.idioma " +
                        "JOIN p.categorias c " +
                        "WHERE c.id = :catId " +
                        "ORDER BY p.titulo ASC, p.id ASC";
                peliculas = em.createQuery(hql, Pelicula.class)
                        .setParameter("catId", categoriaId)
                        .getResultList();
            }

            List<Fila> filas = new ArrayList<>();
            for (Pelicula p : peliculas) {
                filas.add(new Fila(
                        p.getId(),
                        p.getTitulo(),
                        p.getIdioma().getNombre(),
                        p.getTarifa()));
            }
            return filas;
        } finally {
            em.close();
        }
    }

    // =========================================================================
    // TODO 3: Cargar el detalle completo de una película
    // =========================================================================
    @Override
    public Detalle cargar(int peliculaId) {
        EntityManager em = emf.createEntityManager();
        try {
            Pelicula p = em.find(Pelicula.class, peliculaId);
            if (p == null) {
                throw new IllegalArgumentException("No existe ninguna película con ID " + peliculaId + ".");
            }

            // Leemos el idioma mientras em sigue abierto
            String nombreIdioma = p.getIdioma().getNombre();

            // Leemos TODAS sus categorías (no solo la filtrada) mientras em sigue abierto
            List<Opcion> categoriasDetalle = new ArrayList<>();
            for (Categoria c : p.getCategorias()) {
                categoriasDetalle.add(new Opcion(c.getId(), c.getNombre()));
            }

            // Ordenamos por nombre y luego por ID tal como exige el enunciado
            categoriasDetalle.sort(
                    Comparator.comparing(Opcion::getNombre)
                            .thenComparingInt(Opcion::getId));

            return new Detalle(
                    p.getId(),
                    p.getTitulo(),
                    nombreIdioma,
                    p.getTarifa(),
                    p.getDiasAlquiler(),
                    categoriasDetalle);
        } finally {
            em.close();
        }
    }

    // =========================================================================
    // TODO 4: Guardar tarifa, duración y nueva categoría en una única transacción
    // =========================================================================
    @Override
    public void guardar(Cambios cambios) {
        // La validación básica se ejecuta al entrar
        Validacion.comprobar(cambios);

        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();

            // 1. Recuperar película y comprobar existencia
            Pelicula pelicula = em.find(Pelicula.class, cambios.getPeliculaId());
            if (pelicula == null) {
                throw new IllegalArgumentException("La película con ID " + cambios.getPeliculaId() + " no existe.");
            }

            // 2. Si se eligió añadir categoría, comprobar existencia y que no esté repetida
            if (cambios.getCategoriaId() != null) {
                Categoria nuevaCat = em.find(Categoria.class, cambios.getCategoriaId());
                if (nuevaCat == null) {
                    throw new IllegalArgumentException("La categoría seleccionada no existe.");
                }

                // Comparamos los IDs de las categorías que ya tiene la película
                for (Categoria existente : pelicula.getCategorias()) {
                    if (existente.getId().equals(nuevaCat.getId())) {
                        throw new IllegalArgumentException(
                                "La película ya tiene asignada la categoría '" + nuevaCat.getNombre() + "'.");
                    }
                }

                // Añadimos la categoría a la colección gestionada (sin borrar las anteriores)
                pelicula.getCategorias().add(nuevaCat);
            }

            // 3. Modificamos tarifa y días sobre la entidad gestionada
            pelicula.setTarifa(cambios.getTarifa());
            pelicula.setDiasAlquiler(cambios.getDias());

            // 4. Confirmamos todos los cambios juntos
            tx.commit();

        } catch (RuntimeException e) {
            // Si algo falló y la transacción sigue abierta, deshacemos todo
            if (tx.isActive()) {
                tx.rollback();
            }
            throw e; // Propagamos el error para que Swing muestre el aviso
        } finally {
            // Pase lo que pase, cerramos el gestor
            em.close();
        }
    }
}