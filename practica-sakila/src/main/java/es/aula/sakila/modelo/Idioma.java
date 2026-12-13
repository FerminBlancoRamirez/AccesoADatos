package es.aula.sakila.modelo;

import jakarta.persistence.*; // Importa todas las etiquetas de Hibernate/JPA

@Entity // 1. Le dice a Hibernate: "Esta clase representa una tabla en la base de datos"
@Table(name = "language") // 2. "La tabla de MySQL se llama exactamente 'language'"
public class Idioma {

    @Id // 3. Marca que este atributo es la Clave Primaria (PRIMARY KEY)
    @GeneratedValue(strategy = GenerationType.IDENTITY) // 4. El ID se autogenera en MySQL (AUTO_INCREMENT)
    @Column(name = "language_id") // 5. Une este atributo 'id' con la columna 'language_id' de MySQL
    private Integer id;

    @Column(name = "name") // 6. Une este atributo 'nombre' con la columna 'name' de MySQL
    private String nombre;

    // 7. OBLIGATORIO: Hibernate necesita un constructor vacío para poder crear
    // objetos 'Idioma' en memoria cuando lee filas de MySQL.
    public Idioma() {
    }

    // 8. Getters y Setters normales de Java para leer y cambiar los valores
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}