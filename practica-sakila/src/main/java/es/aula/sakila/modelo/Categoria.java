package es.aula.sakila.modelo;

import jakarta.persistence.*;

@Entity
@Table(name = "category") // Tabla 'category' de Sakila
public class Categoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "category_id") // Columna 'category_id'
    private Integer id;

    @Column(name = "name") // Columna 'name'
    private String nombre;

    public Categoria() {
    }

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