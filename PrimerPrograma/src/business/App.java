package business;

import model.Animal;
import model.Jirafa;

/**
 *
 * @author asset
 */
public class App {

    public static void main(String[] args) {
        NuevaVista vista = new NuevaVista();

        System.out.println(vista.getMsg());

        Jirafa animal = new Jirafa();
        animal.getColor();
    }
}
