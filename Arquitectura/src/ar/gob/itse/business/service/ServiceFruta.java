package ar.gob.itse.business.service;

import ar.gob.itse.business.model.Fruta;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author asset
 */
public class ServiceFruta {

    List<Fruta> frutas;

    public ServiceFruta() {
        frutas = dataMock();
    }

    private List<Fruta> dataMock() {

        List<Fruta> datos = new ArrayList<>();
        datos.add(new Fruta("Manzana", 50.0, 10));
        datos.add(new Fruta("Banana", 30.0, 0));
        datos.add(new Fruta("Naranja", 40.0, 5));
        datos.add(new Fruta("Pera", 60.0, 2));
        datos.add(new Fruta("Anana", 70.0, 0));
        return datos;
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
        Fruta masCara = frutas.get(0);
        for (Fruta fruta : frutas) {
            if (fruta.getPrecio() > masCara.getPrecio()) {
                masCara = fruta;
            }
        }
        return masCara;
    }
}
