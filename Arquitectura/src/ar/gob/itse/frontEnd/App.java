package ar.gob.itse.frontEnd;

import ar.gob.itse.business.service.ServiceFruta;
import ar.gob.itse.frontEnd.controller.ControllerFruta;
import ar.gob.itse.frontEnd.view.VistaFruta;

/**
 *
 * @author asset
 */
public class App {

    public static void main(String[] args) {

        ServiceFruta servicio = new ServiceFruta();
        VistaFruta vista = new VistaFruta();
        ControllerFruta controller = new ControllerFruta(servicio, vista);
        controller.iniciar();
    }
}
