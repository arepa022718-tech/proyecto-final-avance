import retails.logica.GestorTienda;
import retails.consola.InterfazTexto;

public class AppRunner {

    public static void main(String[] args) {

        GestorTienda motor = new GestorTienda();
        motor.cargarDatosIniciales();

        InterfazTexto vista = new InterfazTexto(motor);
        vista.arrancar();
    }
}