package es.aula.sakila.modelo;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "film")
public class Pelicula {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "film_id")
    private Integer id;

    @Column(name = "title")
    private String titulo;

    // Usamos BigDecimal para dinero porque float/double pierden precisión con los decimales
    @Column(name = "rental_rate")
    private BigDecimal tarifa;

    @Column(name = "rental_duration")
    private Integer diasAlquiler;

    // RELACIÓN 1: Muchos a Uno con Idioma
    // fetch = FetchType.LAZY significa: "No traigas los datos del idioma de la BD 
    // hasta que alguien llame a pelicula.getIdioma()" (ahorra memoria).
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "language_id") // Es @JoinColumn (y no @Column) porque apunta a otra entidad
    private Idioma idioma;

    // RELACIÓN 2: Muchos a Muchos con Categoria
    // Usamos Set (conjunto) en vez de List para evitar categorías duplicadas automáticamente.
    @ManyToMany
    @JoinTable(
        name = "film_category", // Nombre de la tabla puente en MySQL
        joinColumns = @JoinColumn(name = "film_id"), // Columna que apunta a ESTA clase (Pelicula)
        inverseJoinColumns = @JoinColumn(name = "category_id") // Columna que apunta a la OTRA clase (Categoria)
    )
    private Set<Categoria> categorias = new HashSet<>();

    public Pelicula() {
    }

    // Getters y Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public BigDecimal getTarifa() { return tarifa; }
    public void setTarifa(BigDecimal tarifa) { this.tarifa = tarifa; }

    public Integer getDiasAlquiler() { return diasAlquiler; }
    public void setDiasAlquiler(Integer diasAlquiler) { this.diasAlquiler = diasAlquiler; }

    public Idioma getIdioma() { return idioma; }
    public void setIdioma(Idioma idioma) { this.idioma = idioma; }

    public Set<Categoria> getCategorias() { return categorias; }
    public void setCategorias(Set<Categoria> categorias) { this.categorias = categorias; }
}