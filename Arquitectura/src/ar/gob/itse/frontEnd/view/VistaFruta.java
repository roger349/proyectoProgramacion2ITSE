package ar.gob.itse.frontEnd.view;

import ar.gob.itse.business.model.Fruta;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author asset
 */
public class VistaFruta {

    Scanner scanner;

    public VistaFruta() {
        scanner = new Scanner(System.in);
    }

    public void mostrarMenu() {
        mostrarMensaje("");
        mostrarMensaje("----- Menú de Opciones -----");
        mostrarMensaje("1 - Buscar frutas");
        mostrarMensaje("2 - la Fruta más cara");
        mostrarMensaje("0 - Salir");
        mostrarMensaje("Ingresar opción: ");
    }

    public int leerOpcion() {
        return Integer.parseInt(scanner.nextLine());
    }

    public String leerTexto(String mensaje) {
        mostrarMensaje(mensaje);
        return scanner.nextLine();
    }

    public void mostrarFrutas(List<Fruta> frutas) {
        if (frutas.isEmpty()) {
            mostrarMensaje("No hay frutas con ese criterio de búsqueda.");
        } else {
            frutas.forEach(fruta -> mostrarMensaje(fruta.toString()));
        }
    }

    public void mostrarFruta(Fruta fruta) {
        mostrarMensaje(fruta.toString());
    }

    public void mostrarMensaje(String msg) {
        System.out.println(msg);
    }
}
