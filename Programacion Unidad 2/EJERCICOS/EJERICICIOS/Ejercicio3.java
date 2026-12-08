package EJERICICIOS;

import java.util.Scanner;

public class Ejercicio3 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int cantidad_trabajadores;
        int total_procesado;
        int registros_validos;
        int registros_rechazados;
        int grupo, j, categoria, registros_grupo;

        double horas_trabajadas;
        double acumulador_horas;
        double acumulador_grupo;
        double promedio;
        double mayor, menor;

        String repetir;

        do {

            // Inicializar variables
            total_procesado = 0;
            registros_validos = 0;
            registros_rechazados = 0;
            acumulador_horas = 0;
            mayor = 0;
            menor = 0;

            System.out.print("Ingrese la cantidad de trabajadores: ");
            cantidad_trabajadores = entrada.nextInt();

            while (cantidad_trabajadores <= 0) {
                System.out.println("Cantidad incorrecta.");
                System.out.print("Ingrese nuevamente: ");
                cantidad_trabajadores = entrada.nextInt();
            }

            // Procesar grupos de 8 trabajadores
            for (grupo = 1; total_procesado < cantidad_trabajadores; grupo++) {

                acumulador_grupo = 0;
                registros_grupo = 0;

                System.out.println("\n===== GRUPO " + grupo + " =====");

                // Procesar los registros
                for (j = 1; j <= 8 && total_procesado < cantidad_trabajadores; j++) {

                    System.out.println("\nTrabajador " + (total_procesado + 1));

                    System.out.print("Ingrese las horas trabajadas: ");
                    horas_trabajadas = entrada.nextDouble();

                    // Validar las horas
                    while (horas_trabajadas < 0 || horas_trabajadas > 240) {

                        registros_rechazados++;

                        System.out.println("Horas invalidas. Deben estar entre 0 y 240.");

                        System.out.print("Ingrese nuevamente: ");
                        horas_trabajadas = entrada.nextDouble();
                    }

                    // Contar registros validos
                    total_procesado++;
                    registros_validos++;
                    registros_grupo++;

                    // Acumular horas
                    acumulador_horas += horas_trabajadas;
                    acumulador_grupo += horas_trabajadas;

                    // Calcular mayor y menor
                    if (registros_validos == 1) {
                        mayor = horas_trabajadas;
                        menor = horas_trabajadas;
                    } else {

                        if (horas_trabajadas > mayor) {
                            mayor = horas_trabajadas;
                        }

                        if (horas_trabajadas < menor) {
                            menor = horas_trabajadas;
                        }
                    }

                    // Clasificar las horas
                    if (horas_trabajadas >= 0) {

                        if (horas_trabajadas < 80) {
                            categoria = 1;

                            if (horas_trabajadas < 40) {
                                System.out.println("Asistencia muy baja.");
                            } else {
                                System.out.println("Asistencia baja.");
                            }

                        } else if (horas_trabajadas <= 160) {
                            categoria = 2;

                        } else {
                            categoria = 3;
                        }

                        // Clasificacion multiple
                        switch (categoria) {

                            case 1:
                                System.out.println("Clasificacion: ASISTENCIA BAJA");
                                break;

                            case 2:
                                System.out.println("Clasificacion: ASISTENCIA MEDIA");
                                break;

                            case 3:
                                System.out.println("Clasificacion: ASISTENCIA ALTA");

                                if (horas_trabajadas >= 200) {
                                    System.out.println("Horas de trabajo elevadas.");
                                } else {
                                    System.out.println("Horas de trabajo superiores.");
                                }
                                break;
                        }
                    }
                }

                // Resultado parcial del grupo
                System.out.println("\n--- RESULTADO DEL GRUPO " + grupo + " ---");

                System.out.println("Trabajadores procesados: " + registros_grupo);
                System.out.println("Total de horas: " + acumulador_grupo);
            }

            // Calcular promedio
            promedio = acumulador_horas / registros_validos;

            // Informe final
            System.out.println("\n===== INFORME FINAL =====");

            System.out.println("Total procesado: " + total_procesado);
            System.out.println("Registros validos: " + registros_validos);
            System.out.println("Registros rechazados: " + registros_rechazados);
            System.out.println("Total de horas: " + acumulador_horas);
            System.out.println("Promedio de horas: " + promedio);
            System.out.println("Mayor valor: " + mayor);
            System.out.println("Menor valor: " + menor);

            // Clasificacion final
            System.out.println("\nClasificacion final:");

            if (promedio < 80) {
                System.out.println("ASISTENCIA BAJA");
            } else if (promedio <= 160) {
                System.out.println("ASISTENCIA MEDIA");
            } else {
                System.out.println("ASISTENCIA ALTA");
            }

            // Repetir operacion
            System.out.print("\nDesea realizar otra operacion? (si/no): ");
            repetir = entrada.next();

        } while (repetir.equalsIgnoreCase("si"));

        System.out.println("Sistema finalizado.");

        entrada.close();
    }
}
