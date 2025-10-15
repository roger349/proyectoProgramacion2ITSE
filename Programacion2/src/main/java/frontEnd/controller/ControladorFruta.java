package frontEnd.controller;

import java.util.List;
import backEnd.model.Fruta;
import backEnd.service.ServicioFruta;
import frontEnd.view.VistaFruta;

/**
 *
 * @author asset
 */
public class ControladorFruta {

    private final ServicioFruta servicio;
    private final VistaFruta vista;

    public ControladorFruta(ServicioFruta servicio, VistaFruta vista) {
        this.servicio = servicio;
        this.vista = vista;
    }

    public void iniciar() {
        int opcion;
        do {
            vista.mostrarMenu();
            opcion = vista.leerOpcion();
            switch (opcion) {
                case 1 -> {
                    String nombre = vista.leerTexto("Ingrese nombre o parte de nombre de la fruta a buscar: ");
                    List<Fruta> resultado = servicio.buscarPorNombre(nombre);
                    vista.mostrarFrutas(resultado);
                }
                case 2 -> {
                    Fruta cara = servicio.frutaMasCara();
                    vista.mostrarFruta(cara);
                }
                case 3 -> {
                    Fruta economica = servicio.frutaMasEconomica();
                    vista.mostrarFruta(economica);
                }
                case 4 -> {
                    List<Fruta> sinExistencia = servicio.frutasSinExistencia();
                    vista.mostrarFrutas(sinExistencia);
                }
                case 0 ->
                    vista.mostrarMensaje("Saliendo...");
                default ->
                    vista.mostrarMensaje("Opción inválida, intente de nuevo.");
            }
        } while (opcion != 0);
    }
}
