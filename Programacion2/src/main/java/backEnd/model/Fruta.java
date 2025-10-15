package backEnd.model;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;

/**
 *
 * @author asset
 */
public class Fruta {

    private String nombre;
    private double precio;
    private int cantidad;

    public Fruta(String nombre, double precio, int cantidad) {
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    // Getters y setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    @Override
    public String toString() {
        String formatoPatron = "#,##0.00";
        DecimalFormatSymbols formatoSymbols = new DecimalFormatSymbols();
        formatoSymbols.setDecimalSeparator(',');
        formatoSymbols.setGroupingSeparator('.');
        DecimalFormat formatoNumero = new DecimalFormat(formatoPatron, formatoSymbols);
        return "Fruta{"
                + "nombre='" + nombre + '\''
                + ", precio=" + formatoNumero.format(precio)
                + ", cantidad=" + cantidad
                + '}';
    }
}
