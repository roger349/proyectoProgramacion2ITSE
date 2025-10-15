package frontEnd.view;

import java.util.List;
import java.util.Scanner;
import backEnd.model.Fruta;

/**
 *
 * @author asset
 */
public class VistaFruta {

    private final Scanner scanner;

    public VistaFruta() {
        scanner = new Scanner(System.in);
    }

    public void mostrarMenu() {
        mostrarMensaje("");
        mostrarMensaje("===== Menú de Opciones =====");
        mostrarMensaje("1 - Buscar frutas");
        mostrarMensaje("2 - la Fruta más cara");
        mostrarMensaje("3 - la Fruta más económica");
        mostrarMensaje("4 - Mostrar frutas sin existencia");
        mostrarMensaje("0 - Salir");
        mostrarMensajeSinLn("Ingrese opción: ");
    }

    public int leerOpcion() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public String leerTexto(String mensaje) {
        mostrarMensaje(mensaje);
        return scanner.nextLine();
    }

    public void mostrarFrutas(List<Fruta> frutas) {
        if (frutas.isEmpty()) {
            mostrarMensaje("No se encontraron frutas.");
        } else {
            frutas.forEach(fruta -> mostrarMensaje(fruta.toString()));
        }
    }

    public void mostrarFruta(Fruta fruta) {
        if (fruta == null) {
            mostrarMensaje("No hay frutas para mostrar.");
        } else {
            mostrarMensaje(fruta.toString());
        }
    }

    public void mostrarMensaje(String msg) {
        System.out.println(msg);
    }

    public void mostrarMensajeSinLn(String msg) {
        System.out.print(msg);
    }
}
