package frontEnd;

import backEnd.service.ServicioFruta;
import frontEnd.controller.ControladorFruta;
import frontEnd.view.VistaFruta;

/**
 *
 * @author asset
 */
public class App {

    public static void main(String[] args) {
        try {
            ServicioFruta servicio = new ServicioFruta();
            VistaFruta vista = new VistaFruta();
            ControladorFruta controlador = new ControladorFruta(servicio, vista);
            controlador.iniciar();
        } catch (Exception e) {
            System.err.println("Error: frontEnd.App.main()");
            System.err.println(e.getMessage());
            System.err.println(e.toString());
        } finally {
            System.out.println("frontEnd.App.main() finaliza.");
        }
    }
}
