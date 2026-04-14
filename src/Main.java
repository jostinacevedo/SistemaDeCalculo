import controlador.Controlador;
import vista.Formulario;

public class Main {
    public static void main(String[] args) {
        Formulario vista = new Formulario();
        new Controlador(vista);
        vista.setVisible(true);
    }
}