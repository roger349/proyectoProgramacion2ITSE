
/**
 *
 * @author asset
 */
public class Numero {

    public boolean isPar(int numero) {
        boolean resultado = true;
        if (0 != numero % 2) {
            resultado = false;
        }
        return resultado;
    }

    public static void main(String[] args) {

        Numero numero = new Numero();
        System.out.println(numero.isPar(123));
    }
}
