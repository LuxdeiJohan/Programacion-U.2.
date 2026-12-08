package EJERICICIOS;

import java.util.Scanner;

public class Ejercicio4 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int cantidad_facturas;
        int total_procesado;
        int registros_validos;
        int registros_rechazados;
        int grupo, j, categoria, registros_grupo;

        double importe;
        double acumulador_importes;
        double acumulador_grupo;
        double promedio, mayor, menor;

        String repetir;

        do {

            total_procesado = 0;
            registros_validos = 0;
            registros_rechazados = 0;
            acumulador_importes = 0;
            mayor = 0;
            menor = 0;

            System.out.print("Ingrese la cantidad de facturas: ");
            cantidad_facturas = entrada.nextInt();

            while (cantidad_facturas <= 0) {
                System.out.print("Ingrese una cantidad mayor que cero: ");
                cantidad_facturas = entrada.nextInt();
            }

            for (grupo = 1; total_procesado < cantidad_facturas; grupo++) {

                acumulador_grupo = 0;
                registros_grupo = 0;

                System.out.println("\\nGrupo " + grupo);

                for (j = 1; j <= 8 && total_procesado < cantidad_facturas; j++) {

                    System.out.print("Ingrese el importe de la factura: ");
                    importe = entrada.nextDouble();

                    while (importe < 1 || importe > 10000) {
                        registros_rechazados++;

                        System.out.println("Importe no valido.");
                        System.out.print("Ingrese un valor entre 1 y 10000: ");
                        importe = entrada.nextDouble();
                    }

                    total_procesado++;
                    registros_validos++;

                    acumulador_importes = acumulador_importes + importe;
                    acumulador_grupo = acumulador_grupo + importe;
                    registros_grupo++;

                    if (registros_validos == 1) {
                        mayor = importe;
                        menor = importe;
                    } else {
                        if (importe > mayor) {
                            mayor = importe;
                        }

                        if (importe < menor) {
                            menor = importe;
                        }
                    }

                    if (importe <= 100) {
                        categoria = 1;

                        if (importe <= 50) {
                            System.out.println("Importe muy bajo");
                        } else {
                            System.out.println("Importe bajo");
                        }

                    } else if (importe <= 1000) {
                        categoria = 2;
                    } else {
                        categoria = 3;
                    }

                    switch (categoria) {
                        case 1:
                            System.out.println("Categoria: BAJA");
                            break;

                        case 2:
                            System.out.println("Categoria: MEDIA");
                            break;

                        case 3:
                            System.out.println("Categoria: ALTA");
                            break;
                    }
                }

                System.out.println("Total del grupo " + grupo + ": $" + acumulador_grupo);
                System.out.println("Facturas del grupo: " + registros_grupo);
            }

            promedio = acumulador_importes / registros_validos;

            System.out.println("\\n----- REPORTE FINAL -----");
            System.out.println("Total de facturas procesadas: " + total_procesado);
            System.out.println("Facturas validas: " + registros_validos);
            System.out.println("Importes rechazados: " + registros_rechazados);
            System.out.println("Suma de importes: $" + acumulador_importes);
            System.out.println("Promedio: $" + promedio);
            System.out.println("Importe mayor: $" + mayor);
            System.out.println("Importe menor: $" + menor);

            if (promedio <= 100) {
                System.out.println("Clasificacion final: BAJA");
            } else if (promedio <= 1000) {
                System.out.println("Clasificacion final: MEDIA");
            } else {
                System.out.println("Clasificacion final: ALTA");
            }

            System.out.print("\\n¿Desea realizar otra operacion? (si/no): ");
            repetir = entrada.next();

        } while (repetir.equalsIgnoreCase("si"));

        entrada.close();
    }
}