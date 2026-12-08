package EJERICICIOS;

import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int cantidad_huespedes;
        int noches;
        int total_procesado;
        int registros_validos;
        int registros_rechazados;
        int acumulador_noches;
        int acumulador_grupo;
        int mayor;
        int menor;
        int promedio;
        int grupo;
        int i;
        int j;
        int categoria;

        String repetir;

        do {

            // Inicializar acumuladores y contadores
            total_procesado = 0;
            registros_validos = 0;
            registros_rechazados = 0;
            acumulador_noches = 0;
            mayor = 0;
            menor = 0;

            System.out.print("Ingrese la cantidad de huespedes: ");
            cantidad_huespedes = entrada.nextInt();

            while (cantidad_huespedes <= 0) {
                System.out.println("La cantidad debe ser mayor que cero.");
                System.out.print("Ingrese nuevamente: ");
                cantidad_huespedes = entrada.nextInt();
            }

            // Ciclo para procesar grupos de 8 registros
            for (grupo = 1; total_procesado < cantidad_huespedes; grupo++) {

                acumulador_grupo = 0;

                System.out.println("\n===== GRUPO " + grupo + " =====");

                // Ciclo anidado para procesar los 8 registros
                for (j = 1; j <= 8 &&
                        total_procesado < cantidad_huespedes; j++) {

                    System.out.println("\nHuesped " + (total_procesado + 1));

                    System.out.print("Ingrese las noches reservadas: ");
                    noches = entrada.nextInt();

                    // Validar los datos con while
                    while (noches < 1 || noches > 30) {

                        registros_rechazados++;

                        System.out.println("Dato invalido. "
                                + "Las noches deben estar entre 1 y 30.");

                        System.out.print("Ingrese nuevamente: ");
                        noches = entrada.nextInt();
                    }

                    // Actualizar contadores y acumuladores
                    total_procesado++;
                    registros_validos++;

                    acumulador_noches += noches;
                    acumulador_grupo += noches;

                    // Determinar mayor y menor
                    if (registros_validos == 1) {
                        mayor = noches;
                        menor = noches;
                    } else {
                        if (noches > mayor) {
                            mayor = noches;
                        }

                        if (noches < menor) {
                            menor = noches;
                        }
                    }

                    // Clasificacion mediante condiciones
                    if (noches >= 1) {

                        if (noches <= 5) {
                            categoria = 1;

                            // Condicion anidada
                            if (noches <= 3) {
                                System.out.println("Estadia muy corta.");
                            } else {
                                System.out.println("Estadia corta.");
                            }

                        } else if (noches <= 15) {
                            categoria = 2;

                        } else {
                            categoria = 3;
                        }

                        // Condicion multiple: switch
                        switch (categoria) {

                            case 1:
                                System.out.println("Clasificacion: "
                                        + "ESTADIA CORTA");
                                break;

                            case 2:
                                System.out.println("Clasificacion: "
                                        + "ESTADIA MEDIA");
                                break;

                            case 3:
                                System.out.println("Clasificacion: "
                                        + "ESTADIA LARGA");

                                if (noches >= 23) {
                                    System.out.println(
                                            "Reserva de larga duracion.");
                                } else {
                                    System.out.println(
                                            "Reserva de duracion prolongada.");
                                }
                                break;
                        }
                    }
                }

                // Resultado parcial del grupo
                System.out.println("\n--- RESULTADO DEL GRUPO "
                        + grupo + " ---");

                System.out.println("Registros del grupo: " + j);
                System.out.println("Total de noches: " + acumulador_grupo);
            }

            // Calcular promedio general
            promedio = acumulador_noches / registros_validos;

            // Informe final
            System.out.println("\n===== INFORME FINAL =====");

            System.out.println("Total procesado: " + total_procesado);
            System.out.println("Registros validos: " + registros_validos);
            System.out.println("Registros rechazados: " + registros_rechazados);
            System.out.println("Total de noches: " + acumulador_noches);
            System.out.println("Promedio de noches: " + promedio);
            System.out.println("Mayor valor: " + mayor);
            System.out.println("Menor valor: " + menor);

            System.out.println("\nClasificacion final:");

            if (promedio <= 5) {
                System.out.println("ESTADIA CORTA");
            } else if (promedio <= 15) {
                System.out.println("ESTADIA MEDIA");
            } else {
                System.out.println("ESTADIA LARGA");
            }

            // Repetir la operacion con do-while
            System.out.print("\nDesea realizar otra operacion? (si/no): ");
            repetir = entrada.next();

        } while (repetir.equalsIgnoreCase("si"));

        System.out.println("\nSistema finalizado.");

        entrada.close();
    }
}
