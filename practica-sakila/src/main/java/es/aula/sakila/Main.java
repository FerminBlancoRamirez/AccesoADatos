package es.aula.sakila;

import es.aula.sakila.datos.Catalogo;
import es.aula.sakila.datos.CatalogoHibernate;
import es.aula.sakila.ui.Ventana;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {
        EntityManagerFactory emf;
        try {
            // "sakilaPU" debe coincidir exactamente con <persistence-unit name="sakilaPU">
            // en persistence.xml
            emf = Persistence.createEntityManagerFactory("sakilaPU");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                    null,
                    "No se pudo conectar con la base de datos Sakila.\nRevisa MySQL y persistence.xml:\n"
                            + e.getMessage(),
                    "Error de conexión",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Cierra la fábrica de Hibernate automáticamente al salir de la aplicación
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            if (emf.isOpen()) {
                emf.close();
            }
        }));

        // Creamos nuestro servicio de datos con Hibernate
        Catalogo catalogo = new CatalogoHibernate(emf);

        // Swing siempre debe arrancarse en su propio hilo gráfico (EDT)
        SwingUtilities.invokeLater(() -> new Ventana(catalogo));
    }
}