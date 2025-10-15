package ar.gob.itse.business.model;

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

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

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

    @Override
    public String toString() {
        String formatoPatron = "#,##0.00";
        DecimalFormatSymbols formatoSymbols = new DecimalFormatSymbols();
        formatoSymbols.setDecimalSeparator(',');
        formatoSymbols.setGroupingSeparator('.');
        DecimalFormat formatoNumero = new DecimalFormat(formatoPatron, formatoSymbols);
        StringBuilder sb = new StringBuilder();
        //sb.append("Fruta{");
        sb.append("").append(nombre);
        sb.append(";").append(formatoNumero.format(precio));
        sb.append(";").append(cantidad);
        //sb.append('}');
        return sb.toString();
    }

}
