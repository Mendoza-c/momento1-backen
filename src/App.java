import model.Eventos;
import service.servicioEventos;


public class App {

    public static void main(String[] args) {

        servicioEventos servicio = new servicioEventos();

        Eventos e1 = new Eventos("Concierto regueton", 100);
        Eventos e2 = new Eventos("Festival sanpacho", 80);

        servicio.agregar(e1);
        servicio.agregar(e2);

        servicio.mostrar();
    }
}
