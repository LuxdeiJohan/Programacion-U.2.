package EJERICICIOS;

import java.util.Scanner;

public class Ejercicio11 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int opcion;
        int cantidadGrupos = 0;
        boolean hayResultados = false;

        int[][] puntuaciones = null;
        int[] totalesGrupo = null;
        double[] promediosGrupo = null;
        int[] maximosGrupo = null;
        int[] minimosGrupo = null;
        int[] bajosGrupo = null;
        int[] mediosGrupo = null;
        int[] altosGrupo = null;
        int[] excelentesGrupo = null;
        int[] especialesGrupo = null;
        int[] extremosGrupo = null;

        int rechazados = 0;
        int sumaGeneral = 0;
        int maximoGeneral = 0;
        int minimoGeneral = 0;

        do {
            System.out.println("\n===== MENU DEL TORNEO =====");
            System.out.println("1. Procesar torneo");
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

                // Se crean los arreglos para esta ejecucion
                puntuaciones = new int[cantidadGrupos][8];
                totalesGrupo = new int[cantidadGrupos];
                promediosGrupo = new double[cantidadGrupos];
                maximosGrupo = new int[cantidadGrupos];
                minimosGrupo = new int[cantidadGrupos];
                bajosGrupo = new int[cantidadGrupos];
                mediosGrupo = new int[cantidadGrupos];
                altosGrupo = new int[cantidadGrupos];
                excelentesGrupo = new int[cantidadGrupos];
                especialesGrupo = new int[cantidadGrupos];
                extremosGrupo = new int[cantidadGrupos];

                rechazados = 0;
                sumaGeneral = 0;

                // Ciclo para recorrer los grupos
                for (int grupo = 0; grupo < cantidadGrupos; grupo++) {
                    int sumaGrupo = 0;
                    int bajo = 0;
                    int medio = 0;
                    int alto = 0;
                    int excelente = 0;
                    int especiales = 0;
                    int extremos = 0;

                    System.out.println("\n--- Grupo " + (grupo + 1) + " ---");

                    // Ciclo para ingresar los 8 registros del grupo
                    for (int registro = 0; registro < 8; registro++) {
                        int puntuacion;

                        System.out.print("Ingrese la puntuacion " + (registro + 1) + ": ");
                        puntuacion = teclado.nextInt();

                        // Validacion con Mientras
                        while (puntuacion < 0 || puntuacion > 500) {
                            rechazados++;
                            System.out.print("Dato invalido. Ingrese un valor de 0 a 500: ");
                            puntuacion = teclado.nextInt();
                        }

                        puntuaciones[grupo][registro] = puntuacion;
                        sumaGrupo += puntuacion;
                        sumaGeneral += puntuacion;

                        // Inicializar maximo y minimo con el primer registro
                        if (registro == 0) {
                            maximosGrupo[grupo] = puntuacion;
                            minimosGrupo[grupo] = puntuacion;
                        } else {
                            if (puntuacion > maximosGrupo[grupo]) {
                                maximosGrupo[grupo] = puntuacion;
                            }

                            if (puntuacion < minimosGrupo[grupo]) {
                                minimosGrupo[grupo] = puntuacion;
                            }
                        }

                        // Clasificacion multiple
                        if (puntuacion <= 99) {
                            bajo++;
                        } else if (puntuacion <= 249) {
                            medio++;
                        } else if (puntuacion <= 399) {
                            alto++;
                        } else {
                            excelente++;
                        }

                        // Condicion de puntuacion extrema
                        if (puntuacion == 0 || puntuacion == 500) {
                            extremos++;
                        }

                        // Registro especial: 400 o mas en un grupo par
                        if (puntuacion >= 400) {
                            if ((grupo + 1) % 2 == 0) {
                                especiales++;
                            }
                        }
                    }

                    // Guardar resultados del grupo
                    totalesGrupo[grupo] = sumaGrupo;
                    promediosGrupo[grupo] = sumaGrupo / 8.0;
                    bajosGrupo[grupo] = bajo;
                    mediosGrupo[grupo] = medio;
                    altosGrupo[grupo] = alto;
                    excelentesGrupo[grupo] = excelente;
                    especialesGrupo[grupo] = especiales;
                    extremosGrupo[grupo] = extremos;

                    // Informe parcial
                    System.out.println("\nInforme parcial del grupo " + (grupo + 1));
                    System.out.println("Total de puntos: " + sumaGrupo);
                    System.out.println("Promedio: " + promediosGrupo[grupo]);
                    System.out.println("Maximo: " + maximosGrupo[grupo]);
                    System.out.println("Minimo: " + minimosGrupo[grupo]);
                    System.out.println("Bajo: " + bajo);
                    System.out.println("Medio: " + medio);
                    System.out.println("Alto: " + alto);
                    System.out.println("Excelente: " + excelente);
                    System.out.println("Registros especiales: " + especiales);
                    System.out.println("Puntuaciones extremas: " + extremos);
                }

                // Obtener maximo y minimo general
                maximoGeneral = maximosGrupo[0];
                minimoGeneral = minimosGrupo[0];

                for (int grupo = 1; grupo < cantidadGrupos; grupo++) {
                    if (maximosGrupo[grupo] > maximoGeneral) {
                        maximoGeneral = maximosGrupo[grupo];
                    }

                    if (minimosGrupo[grupo] < minimoGeneral) {
                        minimoGeneral = minimosGrupo[grupo];
                    }
                }

                hayResultados = true;

                // Informe general
                System.out.println("\n===== INFORME GENERAL =====");
                System.out.println("Grupos procesados: " + cantidadGrupos);
                System.out.println("Registros validos: " + (cantidadGrupos * 8));
                System.out.println("Suma general: " + sumaGeneral);
                System.out.println("Promedio general: " + (sumaGeneral / (cantidadGrupos * 8.0)));
                System.out.println("Maximo general: " + maximoGeneral);
                System.out.println("Minimo general: " + minimoGeneral);
                System.out.println("Datos rechazados: " + rechazados);

                int totalBajo = 0;
                int totalMedio = 0;
                int totalAlto = 0;
                int totalExcelente = 0;
                int totalEspeciales = 0;
                int totalExtremos = 0;

                for (int grupo = 0; grupo < cantidadGrupos; grupo++) {
                    totalBajo += bajosGrupo[grupo];
                    totalMedio += mediosGrupo[grupo];
                    totalAlto += altosGrupo[grupo];
                    totalExcelente += excelentesGrupo[grupo];
                    totalEspeciales += especialesGrupo[grupo];
                    totalExtremos += extremosGrupo[grupo];
                }

                int totalRegistros = cantidadGrupos * 8;

                System.out.println("\nPorcentajes por clasificacion:");
                System.out.println("Bajo: " + (totalBajo * 100.0 / totalRegistros) + "%");
                System.out.println("Medio: " + (totalMedio * 100.0 / totalRegistros) + "%");
                System.out.println("Alto: " + (totalAlto * 100.0 / totalRegistros) + "%");
                System.out.println("Excelente: " + (totalExcelente * 100.0 / totalRegistros) + "%");
                System.out.println("Total de especiales: " + totalEspeciales);
                System.out.println("Total de extremos: " + totalExtremos);

                // Comparacion de promedios entre grupos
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
                        System.out.println("Puntuaciones:");

                        for (int registro = 0; registro < 8; registro++) {
                            System.out.print(puntuaciones[grupo][registro] + " ");
                        }

                        System.out.println("\nTotal: " + totalesGrupo[grupo]);
                        System.out.println("Promedio: " + promediosGrupo[grupo]);
                        System.out.println("Maximo: " + maximosGrupo[grupo]);
                        System.out.println("Minimo: " + minimosGrupo[grupo]);
                    }
                } else {
                    System.out.println("Primero debe procesar un torneo.");
                }

            } else if (opcion != 3) {
                System.out.println("Opcion invalida.");
            }

        } while (opcion != 3);

        System.out.println("Programa finalizado.");
        teclado.close();
    }
}





