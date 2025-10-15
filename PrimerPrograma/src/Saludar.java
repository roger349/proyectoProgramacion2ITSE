
/**
 *
 * @author asset
 */
public class Saludar extends Object {

    private String msg;

    public Saludar() {
        System.out.println("Constructor default.");
    }

    public Saludar(String msg) {
        this.msg = msg;
        System.out.println("Constructor con el dato msg.");
    }

    public void execute(String msg) {
        System.out.println(msg);
    }

    public void execute() {
        System.out.println(getMsg());
    }

    public String getMsg() {
        return msg;
    }

    public static void quienSoy() {
        System.out.println("Hola, soy el tipo Saludar.");
    }

    public void setMsg(String msg) {
        if (isValidarMsg(msg)) {
            this.msg = msg;
        } else {
            // lanza un error
        }
    }

    private boolean isValidarMsg(String msg) {
        return true;
    }
}
