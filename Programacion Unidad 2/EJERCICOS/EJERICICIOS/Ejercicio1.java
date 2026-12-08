package EJERICICIOS;


import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int cantidad_participantes;
        int registros_validos = 0;
        int registros_rechazados = 0;
        int total_procesado = 0;

        double puntuacion;
        double acumulado = 0;
        double acumulado_grupo;
        double promedio;
        double mayor_valor = 0;
        double menor_valor = 500;

        String clasificacion;
        String repetir;

        do {
            System.out.print("Ingrese la cantidad de participantes: ");
            cantidad_participantes = sc.nextInt();

            while (cantidad_participantes <= 0) {
                System.out.print("Cantidad invalida. Ingrese nuevamente: ");
                cantidad_participantes = sc.nextInt();
            }

            acumulado = 0;
            acumulado_grupo = 0;
            registros_validos = 0;
            registros_rechazados = 0;
            total_procesado = 0;
            mayor_valor = 0;
            menor_valor = 500;

            int grupos = (cantidad_participantes + 7) / 8;

            for (int grupo = 1; grupo <= grupos; grupo++) {

                System.out.println("\n--- GRUPO " + grupo + " ---");

                acumulado_grupo = 0;

                int registros_grupo = Math.min(8,
                    cantidad_participantes - total_procesado);

                for (int registro = 1;
                     registro <= registros_grupo; registro++) {

                    System.out.println("\nParticipante " +
                        (total_procesado + 1));

                    System.out.print("Ingrese la puntuacion: ");
                    puntuacion = sc.nextDouble();

                    while (puntuacion < 0 || puntuacion > 500) {
                        registros_rechazados++;

                        System.out.println("Puntuacion invalida.");
                        System.out.print("Ingrese nuevamente: ");
                        puntuacion = sc.nextDouble();
                    }

                    registros_validos++;
                    total_procesado++;

                    acumulado += puntuacion;
                    acumulado_grupo += puntuacion;

                    if (puntuacion > mayor_valor) {
                        mayor_valor = puntuacion;
                    }

                    if (puntuacion < menor_valor) {
                        menor_valor = puntuacion;
                    }

                    // Condicional simple
                    if (puntuacion == 500) {
                        System.out.println("Puntuacion maxima.");
                    }

                    // Condicional doble
                    if (puntuacion >= 250) {
                        System.out.println("Rendimiento satisfactorio.");
                    } else {
                        System.out.println("Rendimiento por mejorar.");
                    }

                    // Condicional multiple
                    if (puntuacion <= 124) {
                        clasificacion = "Bajo";
                    } else if (puntuacion <= 249) {
                        clasificacion = "Regular";
                    } else if (puntuacion <= 374) {
                        clasificacion = "Bueno";
                    } else {
                        clasificacion = "Excelente";
                    }

                    System.out.println("Clasificacion: " + clasificacion);

                    // Condicional anidada
                    if (clasificacion.equals("Excelente")) {
                        if (puntuacion == 500) {
                            System.out.println("Puntuacion perfecta.");
                        } else {
                            System.out.println("Excelente desempeño.");
                        }
                    }
                }

                System.out.println("\nAcumulado del grupo " +
                    grupo + ": " + acumulado_grupo);
            }

            promedio = acumulado / registros_validos;

            System.out.println("\n===== INFORME FINAL =====");
            System.out.println("Total procesado: " + total_procesado);
            System.out.println("Registros validos: " + registros_validos);
            System.out.println("Registros rechazados: " + registros_rechazados);
            System.out.println("Acumulado general: " + acumulado);
            System.out.println("Promedio: " + promedio);
            System.out.println("Mayor puntuacion: " + mayor_valor);
            System.out.println("Menor puntuacion: " + menor_valor);

            System.out.print("\n¿Desea repetir la operacion? (si/no): ");
            repetir = sc.next();

        } while (repetir.equalsIgnoreCase("si"));

        System.out.println("Programa finalizado.");

        sc.close();
    }
}
