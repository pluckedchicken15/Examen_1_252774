package itson.entidades.fachada;

import itson.entidades.Clase;
import itson.entidades.Inscripcion;
import java.util.List;

public interface IDominio {

    Clase obtenerClasePorId(String id);

    void agregarAClasesSeleccionadas(Clase clase);

    List<Clase> inscribirClases();

    Inscripcion obtenerInscripcion();
}
