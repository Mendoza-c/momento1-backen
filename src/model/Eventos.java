package model;

public class Eventos {
    private String nombre;
    private double precio;
    public Eventos(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public double getPrecio() {
        return precio;
    }
    public void setPrecio(double precio) {
        this.precio = precio;
        if (precio >0 ) {
            this.precio = precio;
            
        }
    }

    
}
