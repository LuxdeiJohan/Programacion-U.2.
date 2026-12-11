import java.util.Scanner;

public class Ape10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double CAFE = 1.50;
        double SANDWICH = 2.50;
        double JUGO = 2.00;
        int clientes;
        int contador;
        int producto;
        int cantidad;
        String nombre;
        double precio;
        double valor_pagar;
        double total_recaudado = 0;
        double total_cliente = 0;

        System.out.println("Ingrese la cantidad de clientes:");
        clientes = sc.nextInt();

        for (contador = 1; contador <= clientes; contador++) {

            System.out.println("\n Ingrese el nombre del cliente:");
            nombre = sc.next();

            total_cliente = 0;

            for (producto = 1; producto <= 3; producto++) {

                if (producto == 1) {
                    precio = CAFE;
                    System.out.println("1. CAFE $1.50");
                } else if (producto == 2) {
                    precio = SANDWICH;
                    System.out.println("2. SANDWICH $2.50");
                } else {
                    precio = JUGO;
                    System.out.println("3. JUGO NATURAL $2.00");
                }

                System.out.print("Ingrese la cantidad ( Si no desea presione 0)");
                cantidad = sc.nextInt();

                valor_pagar = precio * cantidad;
                total_cliente = total_cliente + valor_pagar;
            }

            total_recaudado = total_recaudado + total_cliente;

            System.out.println("\nCliente: " + nombre);
            System.out.println("Valor a pagar: $" + total_cliente);
        }

        System.out.println("\nTotal recaudado: $" + total_recaudado);

    }
}
