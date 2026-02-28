package itson.entidades.fachada;

import itson.entidades.Clase;
import itson.entidades.Inscripcion;
import java.util.Arrays;
import java.util.List;

public class Dominio implements IDominio {

    private List<Clase> catalogo = Arrays.asList(
        new Clase("1", "Progra I",   "8am 9am",   450.0),
        new Clase("2", "Español",    "10am 11am",  500.0),
        new Clase("3", "Mate",       "3pm 4pm",    550.0),
        new Clase("4", "Historia",   "11am 12pm",  420.0),
        new Clase("5", "Física",     "7am 8am",    480.0),
        new Clase("6", "Química",    "1pm 2pm",    510.0)
    );

    private Inscripcion inscripcion;

    public Dominio() {
        this.inscripcion = new Inscripcion(catalogo);
    }

    @Override
    public Clase obtenerClasePorId(String id) {
        return catalogo.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public void agregarAClasesSeleccionadas(Clase clase) {
        inscripcion.agregarAClasesSeleccionadas(clase);
    }

    @Override
    public List<Clase> inscribirClases() {
        inscripcion.setClasesInscritas(inscripcion.getClasesSeleccionadas());
        return inscripcion.getClasesInscritas();
    }

    @Override
    public Inscripcion obtenerInscripcion() {
        return inscripcion;
    }
}
