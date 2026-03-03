package service;
import java.util.ArrayList;
import model.Eventos;

public class servicioEventos {
    private ArrayList<Eventos> lista = new ArrayList<>();
     public void agregar(Eventos e) {
        lista.add(e);
    }
     public void mostrar() {
        for (Eventos e : lista) {
            System.out.println("Nombre: " + e.getNombre());
            System.out.println("Precio: " + e.getPrecio());
            System.out.println("-----");
        }
    }


     
    
   

  
    
}
