package es.aula.sakila.ui;

import es.aula.sakila.datos.Catalogo;
import java.awt.BorderLayout;
import javax.swing.JFrame;

public class Ventana extends JFrame {

    public Ventana(Catalogo catalogo) {
        super("EDITOR DE PELÍCULAS · SAKILA");
        
        // Al cerrar la ventana con la X, se cierra el programa (y dispara el cierre de Hibernate)
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(950, 520);
        setLocationRelativeTo(null); // Centra la ventana en tu monitor

        // Creamos el formulario que te dio el profesor y lo metemos en la ventana
        FormularioPeliculas formulario = new FormularioPeliculas(catalogo);
        setLayout(new BorderLayout());
        add(formulario, BorderLayout.CENTER);

        // Hacemos visible la ventana y cargamos los datos iniciales
        setVisible(true);
        formulario.iniciar();
    }
}