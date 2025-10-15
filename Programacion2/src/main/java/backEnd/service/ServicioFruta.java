package backEnd.service;

import java.util.ArrayList;
import java.util.List;
import backEnd.model.Fruta;

/**
 *
 * @author asset
 */
public class ServicioFruta {

    private final List<Fruta> frutas;

    public ServicioFruta() {
        frutas = new ArrayList<>();
        frutas.add(new Fruta("Manzana", 50.0, 10));
        frutas.add(new Fruta("Banana", 30.0, 0));
        frutas.add(new Fruta("Naranja", 40.0, 5));
        frutas.add(new Fruta("Pera", 60.0, 2));
        frutas.add(new Fruta("Ananá", 70.0, 0));
    }

    public List<Fruta> obtenerTodas() {
        return frutas;
    }

    public List<Fruta> buscarPorNombre(String nombre) {
        List<Fruta> resultado = new ArrayList<>();
        for (Fruta fruta : frutas) {
            if (fruta.getNombre().toLowerCase().contains(nombre.toLowerCase())) {
                resultado.add(fruta);
            }
        }
        return resultado;
    }

    public Fruta frutaMasCara() {
        if (frutas.isEmpty()) {
            return null;
        }
        Fruta max = frutas.get(0);
        for (Fruta fruta : frutas) {
            if (fruta.getPrecio() > max.getPrecio()) {
                max = fruta;
            }
        }
        return max;
    }

    public Fruta frutaMasEconomica() {
        if (frutas.isEmpty()) {
            return null;
        }
        Fruta min = frutas.get(0);
        for (Fruta fruta : frutas) {
            if (fruta.getPrecio() < min.getPrecio()) {
                min = fruta;
            }
        }
        return min;
    }

    public List<Fruta> frutasSinExistencia() {
        List<Fruta> resultado = new ArrayList<>();
        for (Fruta fruta : frutas) {
            if (fruta.getCantidad() == 0) {
                resultado.add(fruta);
            }
        }
        return resultado;
    }
}
