
import java.util.Scanner;

public class Coordenadas {
    public static void main(String[] args) {

        Scanner leer = new Scanner(System.in);

        double x, y, magnitud, angulo, grados;
        String opcion = "";

        while (!opcion.equalsIgnoreCase("salir")) {

            System.out.print("Ingresa X: ");
            x = leer.nextDouble();

            System.out.print("Ingresa Y: ");
            y = leer.nextDouble();

            magnitud = Math.sqrt((x * x) + (y * y));

            angulo = Math.atan2(y, x);
            grados = Math.toDegrees(angulo);

            if (grados < 0) {
                grados = grados + 360;
            }

            String direccion = "";

            if (x == 0 && y == 0) {
                direccion = "Sin direccion";
            } else if (grados >= 337.5 || grados < 22.5) {
                direccion = "Este";
            } else if (grados < 67.5) {
                direccion = "Noreste";
            } else if (grados < 112.5) {
                direccion = "Norte";
            } else if (grados < 157.5) {
                direccion = "Noroeste";
            } else if (grados < 202.5) {
                direccion = "Oeste";
            } else if (grados < 247.5) {
                direccion = "Suroeste";
            } else if (grados < 292.5) {
                direccion = "Sur";
            } else {
                direccion = "Sureste";
            }

            System.out.println("\n RESULTADO ");
            System.out.println("Magnitud: " + magnitud);
            System.out.println("Angulo: " + grados + " grados");
            System.out.println("Direccion: " + direccion);

            leer.nextLine();

            System.out.print("\nEscriba continuar o salir: ");
            opcion = leer.nextLine();
        }

        System.out.println("Programa finalizado.");
        leer.close();
    }
}
