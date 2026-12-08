package EJERICICIOS;

import java.util.Scanner;

public class Ejercicio16 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int opcion;
        int cantidadGrupos = 0;
        int[] totalesGrupos = new int[0];
        double[] promediosGrupos = new double[0];

        int totalGeneral = 0;
        int maximo = -1;
        int minimo = 501;

        int bajas = 0;
        int medias = 0;
        int altas = 0;
        int muyAltas = 0;
        int especiales = 0;

        boolean hayResultados = false;

        do {
            System.out.println("\n===== SISTEMA DE DISTRIBUCION LOGISTICA =====");
            System.out.println("1. Realizar ejecucion");
            System.out.println("2. Consultar resultados");
            System.out.println("3. Finalizar");
            System.out.print("Seleccione una opcion: ");
            opcion = teclado.nextInt();

            if (opcion == 1) {
                System.out.print("Ingrese la cantidad de grupos: ");
                cantidadGrupos = teclado.nextInt();

                while (cantidadGrupos <= 0) {
                    System.out.print("Debe ingresar una cantidad mayor que cero: ");
                    cantidadGrupos = teclado.nextInt();
                }

                totalesGrupos = new int[cantidadGrupos];
                promediosGrupos = new double[cantidadGrupos];

                totalGeneral = 0;
                maximo = -1;
                minimo = 501;
                bajas = 0;
                medias = 0;
                altas = 0;
                muyAltas = 0;
                especiales = 0;

                for (int grupo = 0; grupo < cantidadGrupos; grupo++) {
                    int totalGrupo = 0;

                    System.out.println("\n--- Grupo " + (grupo + 1) + " ---");

                    for (int registro = 1; registro <= 8; registro++) {
                        int paquetes;

                        System.out.print("Ingrese paquetes del registro " + registro + ": ");
                        paquetes = teclado.nextInt();

                        while (paquetes < 0 || paquetes > 500) {
                            System.out.print("Dato invalido. Ingrese entre 0 y 500: ");
                            paquetes = teclado.nextInt();
                        }

                        totalGrupo = totalGrupo + paquetes;
                        totalGeneral = totalGeneral + paquetes;

                        // Clasificacion mediante condicionales anidadas
                        if (paquetes <= 100) {
                            bajas++;
                        } else {
                            if (paquetes <= 250) {
                                medias++;
                            } else {
                                if (paquetes <= 400) {
                                    altas++;
                                } else {
                                    muyAltas++;
                                }
                            }
                        }

                        // Condicion especial
                        if (paquetes >= 300) {
                            especiales++;
                        }

                        // Valores extremos
                        if (paquetes > maximo) {
                            maximo = paquetes;
                        }

                        if (paquetes < minimo) {
                            minimo = paquetes;
                        }
                    }

                    totalesGrupos[grupo] = totalGrupo;
                    promediosGrupos[grupo] = totalGrupo / 8.0;

                    System.out.println("\nInforme parcial del grupo " + (grupo + 1));
                    System.out.println("Total de paquetes: " + totalGrupo);
                    System.out.println("Promedio: " + promediosGrupos[grupo]);
                }

                hayResultados = true;

                System.out.println("\n===== INFORME GENERAL =====");
                mostrarResultados(cantidadGrupos, totalesGrupos, promediosGrupos,
                        totalGeneral, maximo, minimo, bajas, medias, altas,
                        muyAltas, especiales);

            } else if (opcion == 2) {
                if (hayResultados) {
                    mostrarResultados(cantidadGrupos, totalesGrupos, promediosGrupos,
                            totalGeneral, maximo, minimo, bajas, medias, altas,
                            muyAltas, especiales);
                } else {
                    System.out.println("Todavia no se ha realizado una ejecucion.");
                }

            } else if (opcion != 3) {
                System.out.println("Opcion incorrecta.");
            }

        } while (opcion != 3);

        System.out.println("Programa finalizado.");
        teclado.close();
    }

    public static void mostrarResultados(
            int cantidadGrupos,
            int[] totalesGrupos,
            double[] promediosGrupos,
            int totalGeneral,
            int maximo,
            int minimo,
            int bajas,
            int medias,
            int altas,
            int muyAltas,
            int especiales) {

        int cantidadRegistros = cantidadGrupos * 8;
        double promedioGeneral = totalGeneral / (double) cantidadRegistros;
        double porcentajeEspeciales = especiales * 100.0 / cantidadRegistros;

        System.out.println("Total general de paquetes: " + totalGeneral);
        System.out.println("Promedio general: " + promedioGeneral);
        System.out.println("Maximo: " + maximo);
        System.out.println("Minimo: " + minimo);

        System.out.println("\nClasificaciones:");
        System.out.println("Bajas: " + bajas);
        System.out.println("Medias: " + medias);
        System.out.println("Altas: " + altas);
        System.out.println("Muy altas: " + muyAltas);

        System.out.println("\nEntregas especiales: " + especiales);
        System.out.println("Porcentaje de entregas especiales: "
                + porcentajeEspeciales + "%");

        System.out.println("\nComparacion entre grupos:");
        for (int grupo = 0; grupo < cantidadGrupos; grupo++) {
            System.out.println("Grupo " + (grupo + 1)
                    + ": total = " + totalesGrupos[grupo]
                    + ", promedio = " + promediosGrupos[grupo]);
        }

        int grupoMayor = 0;
        int grupoMenor = 0;

        for (int grupo = 1; grupo < cantidadGrupos; grupo++) {
            if (totalesGrupos[grupo] > totalesGrupos[grupoMayor]) {
                grupoMayor = grupo;
            }

            if (totalesGrupos[grupo] < totalesGrupos[grupoMenor]) {
                grupoMenor = grupo;
            }
        }

        System.out.println("Mayor total: Grupo " + (grupoMayor + 1));
        System.out.println("Menor total: Grupo " + (grupoMenor + 1));
    }
}