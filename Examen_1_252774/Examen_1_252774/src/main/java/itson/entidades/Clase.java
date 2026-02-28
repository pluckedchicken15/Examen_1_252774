package itson.entidades;

public class Clase {
    private String id;
    private String nombre;
    private String horario;
    private double costo;

    public Clase() {
    }
    
    public Clase(String id, String nombre, String horario, double costo) {
        this.id = id;
        this.nombre = nombre;
        this.horario = horario;
        this.costo = costo;
    }

    public String getId() {
        return id; 
    }
    public String getNombre() { 
        return nombre; 
    }
    public String getHorario() { 
        return horario; 
    }
    public double getCosto() {
        return costo; 
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setHorario(String horario) {
        this.horario = horario;
    }

    public void setCosto(double costo) {
        this.costo = costo;
    }

    
    
    
}
