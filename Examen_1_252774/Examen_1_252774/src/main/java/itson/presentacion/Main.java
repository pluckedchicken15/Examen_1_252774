package itson.presentacion;

import itson.entidades.fachada.Dominio;
import itson.entidades.fachada.IDominio;
import itson.presentacion.control.ControlInscripcion;
import itson.presentacion.modelo.Modelo;
import itson.presentacion.vista.IU_InscribirClases;

public class Main {

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> {
            IDominio dominio = new Dominio();
            Modelo modelo = new Modelo(dominio);
            ControlInscripcion control = new ControlInscripcion(modelo);
            IU_InscribirClases vista = new IU_InscribirClases(control);

            modelo.subscribe(vista);

            vista.setVisible(true);

            // Cargar estado inicial
            vista.update(modelo);
        });
    }
}
