
/**
 *
 * @author asset
 */
public class App {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        //App app = new Saludar("Hola Mundo!");
        Saludar app = new Saludar();

        //app.setMsg("Hola Setter!");
        app.execute();
        app.execute("Hola parametro!");
        Saludar.quienSoy();

    }
}
