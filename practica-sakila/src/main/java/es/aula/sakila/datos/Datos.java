package es.aula.sakila.datos;

import java.math.BigDecimal;
import java.util.List;

/**
 * Clases de transferencia de datos (DTOs) entre la interfaz Swing y Hibernate.
 * Contienen datos simples y desconectados de la sesión de base de datos.
 */
public class Datos {

    // 1. Para los desplegables (JComboBox) y la lista de categorías (JList)
    public static class Opcion {
        private final int id;
        private final String nombre;

        public Opcion(int id, String nombre) {
            this.id = id;
            this.nombre = nombre;
        }

        public int getId() {
            return id;
        }

        public String getNombre() {
            return nombre;
        }

        // Swing usa toString() para mostrar el texto en JComboBox y JList
        @Override
        public String toString() {
            return nombre;
        }
    }

    // 2. Para cada fila de la tabla de películas (JTable)
    public static class Fila {
        private final int id;
        private final String titulo;
        private final String idioma;
        private final BigDecimal tarifa;

        public Fila(int id, String titulo, String idioma, BigDecimal tarifa) {
            this.id = id;
            this.titulo = titulo;
            this.idioma = idioma;
            this.tarifa = tarifa;
        }

        public int getId() {
            return id;
        }

        public String getTitulo() {
            return titulo;
        }

        public String getIdioma() {
            return idioma;
        }

        public BigDecimal getTarifa() {
            return tarifa;
        }
    }

    // 3. Para cargar todos los datos de una película en el panel derecho
    public static class Detalle {
        private final int id;
        private final String titulo;
        private final String idioma;
        private final BigDecimal tarifa;
        private final int dias;
        private final List<Opcion> categorias;

        public Detalle(int id, String titulo, String idioma, BigDecimal tarifa, int dias, List<Opcion> categorias) {
            this.id = id;
            this.titulo = titulo;
            this.idioma = idioma;
            this.tarifa = tarifa;
            this.dias = dias;
            this.categorias = categorias;
        }

        public int getId() {
            return id;
        }

        public String getTitulo() {
            return titulo;
        }

        public String getIdioma() {
            return idioma;
        }

        public BigDecimal getTarifa() {
            return tarifa;
        }

        public int getDias() {
            return dias;
        }

        public List<Opcion> getCategorias() {
            return categorias;
        }
    }

    // 4. Para enviar los datos editados desde el formulario hacia Hibernate
    public static class Cambios {
        private final int peliculaId;
        private final BigDecimal tarifa;
        private final int dias;
        private final Integer categoriaId; // Puede ser null si eligió "No añadir"

        public Cambios(int peliculaId, BigDecimal tarifa, int dias, Integer categoriaId) {
            this.peliculaId = peliculaId;
            this.tarifa = tarifa;
            this.dias = dias;
            this.categoriaId = categoriaId;
        }

        public int getPeliculaId() {
            return peliculaId;
        }

        public BigDecimal getTarifa() {
            return tarifa;
        }

        public int getDias() {
            return dias;
        }

        public Integer getCategoriaId() {
            return categoriaId;
        }
    }
}