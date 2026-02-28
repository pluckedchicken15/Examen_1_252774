package itson.entidades;

import java.util.ArrayList;
import java.util.List;

public class Inscripcion {
    private List<Clase> clasesDisponibles;
    private List<Clase> clasesSeleccionadas;
    private List<Clase> clasesInscritas;
    private double total;
    private boolean inscrita;

    public Inscripcion(List<Clase> clasesDisponibles) {
        this.clasesDisponibles = new ArrayList<>(clasesDisponibles);
        this.clasesSeleccionadas = new ArrayList<>();
        this.clasesInscritas = new ArrayList<>();
        this.total = 0.0;
        this.inscrita = false;
    }

    public void agregarAClasesSeleccionadas(Clase clase) {
        eliminarDeDisponibles(clase);  
        actualizarEstado(clase);       
        calcularTotal();               
    }

    private void eliminarDeDisponibles(Clase clase) {
        clasesDisponibles.removeIf(c -> c.getId().equals(clase.getId()));
    }

    private void actualizarEstado(Clase clase) {
        clasesSeleccionadas.add(clase);
    }

    private void calcularTotal() {
        this.total = clasesSeleccionadas.stream().mapToDouble(Clase::getCosto).sum();
    }

    public void setClasesDisponibles(List<Clase> clasesDisponibles) {
        this.clasesDisponibles = clasesDisponibles;
    }

    public void setClasesSeleccionadas(List<Clase> clasesSeleccionadas) {
        this.clasesSeleccionadas = clasesSeleccionadas;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public void setInscrita(boolean inscrita) {
        this.inscrita = inscrita;
    }

    
    public void setClasesInscritas(List<Clase> clasesSeleccionadas) {
        this.clasesInscritas = new ArrayList<>(clasesSeleccionadas);
        this.inscrita = true;
    }

    public List<Clase> getClasesDisponibles() { 
        return new ArrayList<>(clasesDisponibles);
    }
    
    public List<Clase> getClasesSeleccionadas() { 
        return new ArrayList<>(clasesSeleccionadas); 
    }
    
    public List<Clase> getClasesInscritas() { 
        return new ArrayList<>(clasesInscritas); 
    }
    
    public double getTotal() { 
        return total; 
    }
    
    public boolean isInscrita() { 
        return inscrita; 
    }
}
