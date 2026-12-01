package com.segundo.trimestre;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class Main {
    public static void main(String[] args) {
        try (EntityManagerFactory emf = Persistence.createEntityManagerFactory("aulaPU");
                EntityManager em = emf.createEntityManager()) {
            Object nombreBD = em
                    .createNativeQuery("SELECT DATABASE()")
                    .getSingleResult();
            System.out.println("Conexión correcta.");
            System.out.println("Base de datos: " + nombreBD);

            List<Actor> actores = em.createQuery("""
                    SELECT a FROM Actor a ORDER BY a.actor_id
                    """, Actor.class).getResultList();

            System.out.println("El numero de actores es: " + actores.size());
            for (Actor a : actores) {
                System.out.println(a.getActor_id() + " | " + a.getFirst_name() + " | " + a.getLast_name());
            }

            Actor actor = em.find(Actor.class, 1);
            if (actor == null) {
                System.out.println("No existe un actor con ID 1");
            } else {
                System.out.println(actor.getFirst_name() + "|" + actor.getLast_name() + ":");
                for (Film film : actor.getFilms()) {
                    System.out.println("  - " + film.getTitle());
                }
                System.out.println("El total de peliculas es de: " + actor.getFilms().size());
            }
        }
    }
    public static void ejercicio1(){

    }
}
