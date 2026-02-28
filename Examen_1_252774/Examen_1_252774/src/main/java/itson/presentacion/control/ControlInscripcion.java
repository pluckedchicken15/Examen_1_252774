package itson.presentacion.control;

import itson.presentacion.modelo.Modelo;

public class ControlInscripcion {

    private Modelo modelo;

    public ControlInscripcion(Modelo modelo) {
        this.modelo = modelo;
    }

    public void seleccionarClase(String idClase) {
        modelo.seleccionarClase(idClase);
    }

    public void inscribirClases() {
        modelo.inscribirClases();
    }
}
