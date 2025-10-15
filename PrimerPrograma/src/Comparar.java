
/**
 *
 * @author asset
 */
public class Comparar {

    public boolean isIgual(Integer num1, Integer num2) {
        return num1.equals(num2);
    }

    public static void main(String[] args) {

        Comparar comparar = new Comparar();
        Integer num1 = 129;
        System.out.println(comparar.isIgual(-129, -129));
    }
}
