package EJERICICIOS;
import java.util.Scanner;

public class Ejercicio12 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int opcion;
        int cantidadGrupos = 0;
        boolean hayResultados = false;

        int[][] nochesReservadas = null;
        int[] totalesGrupo = null;
        double[] promediosGrupo = null;
        int[] maximosGrupo = null;
        int[] minimosGrupo = null;
        int[] cortasGrupo = null;
        int[] mediasGrupo = null;
        int[] largasGrupo = null;
        int[] extendidasGrupo = null;
        int[] especialesGrupo = null;
        int[] extremosGrupo = null;

        int rechazados = 0;
        int sumaGeneral = 0;

        do {
            System.out.println("\n===== MENU DEL HOTEL =====");
            System.out.println("1. Procesar reservaciones");
            System.out.println("2. Consultar resultados");
            System.out.println("3. Finalizar");
            System.out.print("Seleccione una opcion: ");
            opcion = teclado.nextInt();

            if (opcion == 1) {
                System.out.print("Ingrese la cantidad de grupos: ");
                cantidadGrupos = teclado.nextInt();

                while (cantidadGrupos <= 0) {
                    System.out.print("La cantidad debe ser mayor que cero: ");
                    cantidadGrupos = teclado.nextInt();
                }

                nochesReservadas = new int[cantidadGrupos][8];
                totalesGrupo = new int[cantidadGrupos];
                promediosGrupo = new double[cantidadGrupos];
                maximosGrupo = new int[cantidadGrupos];
                minimosGrupo = new int[cantidadGrupos];
                cortasGrupo = new int[cantidadGrupos];
                mediasGrupo = new int[cantidadGrupos];
                largasGrupo = new int[cantidadGrupos];
                extendidasGrupo = new int[cantidadGrupos];
                especialesGrupo = new int[cantidadGrupos];
                extremosGrupo = new int[cantidadGrupos];

                rechazados = 0;
                sumaGeneral = 0;

                for (int grupo = 0; grupo < cantidadGrupos; grupo++) {
                    int sumaGrupo = 0;
                    int corta = 0;
                    int media = 0;
                    int larga = 0;
                    int extendida = 0;
                    int especiales = 0;
                    int extremos = 0;

                    System.out.println("\n--- Grupo " + (grupo + 1) + " ---");

                    for (int registro = 0; registro < 8; registro++) {
                        int noches;

                        System.out.print("Ingrese las noches de la reservacion "
                                + (registro + 1) + ": ");
                        noches = teclado.nextInt();

                        while (noches < 1 || noches > 30) {
                            rechazados++;
                            System.out.print("Dato invalido. Ingrese de 1 a 30: ");
                            noches = teclado.nextInt();
                        }

                        nochesReservadas[grupo][registro] = noches;
                        sumaGrupo += noches;
                        sumaGeneral += noches;

                        if (registro == 0) {
                            maximosGrupo[grupo] = noches;
                            minimosGrupo[grupo] = noches;
                        } else {
                            if (noches > maximosGrupo[grupo]) {
                                maximosGrupo[grupo] = noches;
                            }

                            if (noches < minimosGrupo[grupo]) {
                                minimosGrupo[grupo] = noches;
                            }
                        }

                        // Clasificacion de la reservacion
                        if (noches <= 3) {
                            corta++;
                        } else if (noches <= 7) {
                            media++;
                        } else if (noches <= 14) {
                            larga++;
                        } else {
                            extendida++;
                        }

                        // Reservacion extrema
                        if (noches == 1 || noches == 30) {
                            extremos++;
                        }

                        // Especial: 15 noches o mas en un grupo par
                        if (noches >= 15) {
                            if ((grupo + 1) % 2 == 0) {
                                especiales++;
                            }
                        }
                    }

                    totalesGrupo[grupo] = sumaGrupo;
                    promediosGrupo[grupo] = sumaGrupo / 8.0;
                    cortasGrupo[grupo] = corta;
                    mediasGrupo[grupo] = media;
                    largasGrupo[grupo] = larga;
                    extendidasGrupo[grupo] = extendida;
                    especialesGrupo[grupo] = especiales;
                    extremosGrupo[grupo] = extremos;

                    System.out.println("\nInforme parcial del grupo " + (grupo + 1));
                    System.out.println("Total de noches: " + sumaGrupo);
                    System.out.println("Promedio: " + promediosGrupo[grupo]);
                    System.out.println("Maximo: " + maximosGrupo[grupo]);
                    System.out.println("Minimo: " + minimosGrupo[grupo]);
                    System.out.println("Corta: " + corta);
                    System.out.println("Media: " + media);
                    System.out.println("Larga: " + larga);
                    System.out.println("Extendida: " + extendida);
                    System.out.println("Reservaciones especiales: " + especiales);
                    System.out.println("Reservaciones extremas: " + extremos);
                }

                hayResultados = true;

                // Calcular maximo y minimo general
                int maximoGeneral = maximosGrupo[0];
                int minimoGeneral = minimosGrupo[0];

                for (int grupo = 1; grupo < cantidadGrupos; grupo++) {
                    if (maximosGrupo[grupo] > maximoGeneral) {
                        maximoGeneral = maximosGrupo[grupo];
                    }

                    if (minimosGrupo[grupo] < minimoGeneral) {
                        minimoGeneral = minimosGrupo[grupo];
                    }
                }

                // Acumular las clasificaciones de todos los grupos
                int totalCortas = 0;
                int totalMedias = 0;
                int totalLargas = 0;
                int totalExtendidas = 0;
                int totalEspeciales = 0;
                int totalExtremos = 0;

                for (int grupo = 0; grupo < cantidadGrupos; grupo++) {
                    totalCortas += cortasGrupo[grupo];
                    totalMedias += mediasGrupo[grupo];
                    totalLargas += largasGrupo[grupo];
                    totalExtendidas += extendidasGrupo[grupo];
                    totalEspeciales += especialesGrupo[grupo];
                    totalExtremos += extremosGrupo[grupo];
                }

                int totalRegistros = cantidadGrupos * 8;

                System.out.println("\n===== INFORME GENERAL =====");
                System.out.println("Grupos procesados: " + cantidadGrupos);
                System.out.println("Reservaciones validas: " + totalRegistros);
                System.out.println("Total de noches: " + sumaGeneral);
                System.out.println("Promedio general: "
                        + (sumaGeneral / (totalRegistros * 1.0)));
                System.out.println("Maximo general: " + maximoGeneral);
                System.out.println("Minimo general: " + minimoGeneral);
                System.out.println("Datos rechazados: " + rechazados);

                System.out.println("\nPorcentajes por clasificacion:");
                System.out.println("Corta: "
                        + (totalCortas * 100.0 / totalRegistros) + "%");
                System.out.println("Media: "
                        + (totalMedias * 100.0 / totalRegistros) + "%");
                System.out.println("Larga: "
                        + (totalLargas * 100.0 / totalRegistros) + "%");
                System.out.println("Extendida: "
                        + (totalExtendidas * 100.0 / totalRegistros) + "%");

                System.out.println("Total de especiales: " + totalEspeciales);
                System.out.println("Total de extremos: " + totalExtremos);

                // Comparar promedios de los grupos
                int grupoMayor = 0;
                int grupoMenor = 0;

                for (int grupo = 1; grupo < cantidadGrupos; grupo++) {
                    if (promediosGrupo[grupo] > promediosGrupo[grupoMayor]) {
                        grupoMayor = grupo;
                    }

                    if (promediosGrupo[grupo] < promediosGrupo[grupoMenor]) {
                        grupoMenor = grupo;
                    }
                }

                System.out.println("\nComparacion entre grupos:");
                System.out.println("Mayor promedio: Grupo " + (grupoMayor + 1)
                        + " con " + promediosGrupo[grupoMayor]);
                System.out.println("Menor promedio: Grupo " + (grupoMenor + 1)
                        + " con " + promediosGrupo[grupoMenor]);

            } else if (opcion == 2) {
                if (hayResultados) {
                    System.out.println("\n===== CONSULTA DE RESULTADOS =====");

                    for (int grupo = 0; grupo < cantidadGrupos; grupo++) {
                        System.out.println("\nGrupo " + (grupo + 1));
                        System.out.println("Noches reservadas:");

                        for (int registro = 0; registro < 8; registro++) {
                            System.out.print(nochesReservadas[grupo][registro] + " ");
                        }

                        System.out.println("\nTotal: " + totalesGrupo[grupo]);
                        System.out.println("Promedio: " + promediosGrupo[grupo]);
                        System.out.println("Maximo: " + maximosGrupo[grupo]);
                        System.out.println("Minimo: " + minimosGrupo[grupo]);
                    }
                } else {
                    System.out.println("Primero debe procesar reservaciones.");
                }

            } else if (opcion != 3) {
                System.out.println("Opcion invalida.");
            }

        } while (opcion != 3);

        System.out.println("Programa finalizado.");
        teclado.close();
    }
}