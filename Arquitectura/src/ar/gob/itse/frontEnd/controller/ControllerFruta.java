package ar.gob.itse.frontEnd.controller;

import ar.gob.itse.business.model.Fruta;
import ar.gob.itse.business.service.ServiceFruta;
import ar.gob.itse.frontEnd.view.VistaFruta;
import java.util.List;

/**
 *
 * @author asset
 */
public class ControllerFruta {

    private ServiceFruta servicio;
    private VistaFruta vista;

    public ControllerFruta(ServiceFruta servicio, VistaFruta vista) {
        this.servicio = servicio;
        this.vista = vista;
    }

    public ServiceFruta getServicio() {
        return servicio;
    }

    public void setServicio(ServiceFruta servicio) {
        this.servicio = servicio;
    }

    public VistaFruta getVista() {
        return vista;
    }

    public void setVista(VistaFruta vista) {
        this.vista = vista;
    }

    public void iniciar() {
        int opcion;
        do {
            getVista().mostrarMenu();
            opcion = getVista().leerOpcion();
            switch (opcion) {
                case 1 -> {
                    String nombre = getVista().leerTexto("Ingresar un nombre o parte del nombre de fruta a buscar: ");
                    List<Fruta> resultado = getServicio().buscarPorNombre(nombre);
                    getVista().mostrarFrutas(resultado);
                }
                case 2 -> {
                    Fruta fruta = getServicio().frutaMasCara();
                    getVista().mostrarFruta(fruta);
                }
                case 0 ->
                    getVista().mostrarMensaje("Saliendo...");
                default ->
                    getVista().mostrarMensaje("Opción inválida, ingresar nuevamente.");
            }
        } while (opcion != 0);
    }
}
