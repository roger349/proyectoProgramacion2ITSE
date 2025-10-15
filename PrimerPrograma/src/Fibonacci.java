
/**
 *
 * @author asset
 */
public class Fibonacci {

    public void generarFor(int limite) {

        long num1 = 0;
        long num2 = 1;
        long suma;
        System.out.print(num1 + " " + num2);
        for (int i = 2; i < limite; i++) {
            suma = num1 + num2;
            System.out.print(" " + suma);
            num1 = num2;
            num2 = suma;
        }
        System.out.println();
    }

    public void generarWhile(int limite) {

        long num1 = 0;
        long num2 = 1;
        long suma = num1 + num2;
        System.out.print(num1 + " " + num2);
        while (suma < limite) {
            System.out.print(" " + suma);
            suma = num1 + num2;
            num1 = num2;
            num2 = suma;
        }
        System.out.println();
    }

    public static void main(String[] args) {

        Fibonacci fibonacci = new Fibonacci();
        fibonacci.generarWhile(1000);

    }
}
