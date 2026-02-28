package itson.entidades.DTOs;

import java.util.List;

public class InscripcionDTO {
    private List<ClaseDTO> clasesDisponibles;
    private List<ClaseDTO> clasesSeleccionadas;
    private double total;
    private boolean inscrita;
    private List<ClaseDTO> clasesInscritas;

    public InscripcionDTO(List<ClaseDTO> clasesDisponibles, List<ClaseDTO> clasesSeleccionadas,
                          double total, boolean inscrita, List<ClaseDTO> clasesInscritas) {
        this.clasesDisponibles = clasesDisponibles;
        this.clasesSeleccionadas = clasesSeleccionadas;
        this.total = total;
        this.inscrita = inscrita;
        this.clasesInscritas = clasesInscritas;
    }

    public List<ClaseDTO> getClasesDisponibles() { 
        return clasesDisponibles; 
    }
    
    public List<ClaseDTO> getClasesSeleccionadas() { 
        return clasesSeleccionadas; 
    }
    
    public double getTotal() { 
        return total; 
    }
    
    public boolean isInscrita() { 
        return inscrita; 
    }
    
    public List<ClaseDTO> getClasesInscritas() { 
        return clasesInscritas;
    }

    public void setClasesDisponibles(List<ClaseDTO> clasesDisponibles) {
        this.clasesDisponibles = clasesDisponibles;
    }

    public void setClasesSeleccionadas(List<ClaseDTO> clasesSeleccionadas) {
        this.clasesSeleccionadas = clasesSeleccionadas;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public void setInscrita(boolean inscrita) {
        this.inscrita = inscrita;
    }

    public void setClasesInscritas(List<ClaseDTO> clasesInscritas) {
        this.clasesInscritas = clasesInscritas;
    }
    
    
}
