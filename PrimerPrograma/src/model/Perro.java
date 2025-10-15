package model;

/**
 *
 * @author asset
 */
public class Perro implements Animal2 {

    private final String nombre = "Perro";

    @Override
    public String getNombre() {
        return nombre;
    }

}
