package EJERICICIOS;

import java.util.Scanner;

public class Ejercicio5 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int cantidad_participantes;
        int total_procesado;
        int registros_validos;
        int registros_rechazados;
        int grupo, j, categoria, registros_grupo;

        int bajo, medio, alto, excelente;

        double nivel;
        double acumulador_niveles;
        double acumulador_grupo;
        double promedio, mayor, menor;

        String repetir;

        do {

            total_procesado = 0;
            registros_validos = 0;
            registros_rechazados = 0;
            acumulador_niveles = 0;

            bajo = 0;
            medio = 0;
            alto = 0;
            excelente = 0;

            mayor = 0;
            menor = 0;

            System.out.print("Ingrese la cantidad de participantes: ");
            cantidad_participantes = entrada.nextInt();

            while (cantidad_participantes <= 0) {
                System.out.print("Ingrese una cantidad mayor que cero: ");
                cantidad_participantes = entrada.nextInt();
            }

            for (grupo = 1; total_procesado < cantidad_participantes; grupo++) {

                acumulador_grupo = 0;
                registros_grupo = 0;

                System.out.println("\nGrupo " + grupo);

                for (j = 1; j <= 8 && total_procesado < cantidad_participantes; j++) {

                    System.out.print("Ingrese el nivel alcanzado: ");
                    nivel = entrada.nextDouble();

                    while (nivel < 0 || nivel > 100) {

                        registros_rechazados++;

                        System.out.println("Nivel no valido.");
                        System.out.print("Ingrese un valor entre 0 y 100: ");
                        nivel = entrada.nextDouble();
                    }

                    total_procesado++;
                    registros_validos++;

                    acumulador_niveles = acumulador_niveles + nivel;
                    acumulador_grupo = acumulador_grupo + nivel;
                    registros_grupo++;

                    if (registros_validos == 1) {
                        mayor = nivel;
                        menor = nivel;
                    } else {
                        if (nivel > mayor) {
                            mayor = nivel;
                        }

                        if (nivel < menor) {
                            menor = nivel;
                        }
                    }

                    if (nivel < 60) {
                        categoria = 1;

                        if (nivel < 30) {
                            System.out.println("Nivel muy bajo");
                        } else {
                            System.out.println("Nivel bajo");
                        }

                    } else if (nivel < 80) {
                        categoria = 2;
                    } else if (nivel < 90) {
                        categoria = 3;
                    } else {
                        categoria = 4;
                    }

                    switch (categoria) {

                        case 1:
                            bajo++;
                            System.out.println("Clasificacion: BAJO");
                            break;

                        case 2:
                            medio++;
                            System.out.println("Clasificacion: MEDIO");
                            break;

                        case 3:
                            alto++;
                            System.out.println("Clasificacion: ALTO");
                            break;

                        case 4:
                            excelente++;
                            System.out.println("Clasificacion: EXCELENTE");
                            break;
                    }

                    if (nivel >= 60) {
                        System.out.println("Participante aprobado");
                    } else {
                        System.out.println("Participante no aprobado");
                    }

                    if (nivel == 100) {
                        System.out.println("Obtuvo el puntaje perfecto");
                    }
                }

                System.out.println("\nTotal del grupo " + grupo + ": " + acumulador_grupo);
                System.out.println("Participantes del grupo: " + registros_grupo);
                System.out.println("Promedio del grupo: " + acumulador_grupo / registros_grupo);
            }

            promedio = acumulador_niveles / registros_validos;

            System.out.println("\n----- REPORTE FINAL -----");

            System.out.println("Total procesado: " + total_procesado);
            System.out.println("Registros validos: " + registros_validos);
            System.out.println("Registros rechazados: " + registros_rechazados);
            System.out.println("Suma de niveles: " + acumulador_niveles);
            System.out.println("Promedio: " + promedio);
            System.out.println("Mayor valor: " + mayor);
            System.out.println("Menor valor: " + menor);

            System.out.println("\n----- CLASIFICACIONES -----");
            System.out.println("Bajo: " + bajo);
            System.out.println("Medio: " + medio);
            System.out.println("Alto: " + alto);
            System.out.println("Excelente: " + excelente);

            if (promedio < 60) {
                System.out.println("Clasificacion final: BAJO");
            } else if (promedio < 80) {
                System.out.println("Clasificacion final: MEDIO");
            } else if (promedio < 90) {
                System.out.println("Clasificacion final: ALTO");
            } else {
                System.out.println("Clasificacion final: EXCELENTE");
            }

            System.out.print("\n¿Desea realizar otra operacion? (si/no): ");
            repetir = entrada.next();

        } while (repetir.equalsIgnoreCase("si"));

        entrada.close();
    }
}
