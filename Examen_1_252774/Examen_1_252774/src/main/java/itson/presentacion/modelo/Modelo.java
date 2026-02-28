package itson.presentacion.modelo;

import itson.entidades.Clase;
import itson.entidades.Inscripcion;
import itson.entidades.DTOs.ClaseDTO;
import itson.entidades.DTOs.InscripcionDTO;
import itson.entidades.fachada.IDominio;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Modelo implements IModelo, ISubject {

    private IDominio dominio;
    private List<IObserver> observers = new ArrayList<>();

    public Modelo(IDominio dominio) {
        this.dominio = dominio;
    }

    public void seleccionarClase(String idClase) {
        Clase clase = dominio.obtenerClasePorId(idClase);
        if (clase != null) {
            dominio.agregarAClasesSeleccionadas(clase);
        }
        notifyObservers();
    }

    public void inscribirClases() {
        dominio.inscribirClases();
        notifyObservers();
    }

    @Override
    public InscripcionDTO getInscripcion() {
        Inscripcion ins = dominio.obtenerInscripcion();
        return new InscripcionDTO(
            convertirLista(ins.getClasesDisponibles()),
            convertirLista(ins.getClasesSeleccionadas()),
            ins.getTotal(),
            ins.isInscrita(),
            convertirLista(ins.getClasesInscritas())
        );
    }

    @Override
    public void subscribe(IObserver observer) {
        if (!observers.contains(observer)) observers.add(observer);
    }

    @Override
    public void notify(IObserver observer) {
        observer.update(this);
    }

    @Override
    public void notifyObservers() {
        for (IObserver o : observers) o.update(this);
    }

    private List<ClaseDTO> convertirLista(List<Clase> clases) {
        return clases.stream()
                .map(c -> new ClaseDTO(c.getId(), c.getNombre(), c.getHorario(), c.getCosto()))
                .collect(Collectors.toList());
    }
}
