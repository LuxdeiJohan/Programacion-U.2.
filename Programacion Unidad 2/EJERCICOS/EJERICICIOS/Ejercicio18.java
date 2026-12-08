package EJERICICIOS;

import java.util.Scanner;

public class Ejercicio18 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int opcion;
        int cantidadGrupos = 0;

        double[] totalesGrupos = new double[0];
        double[] promediosGrupos = new double[0];

        double totalGeneral = 0;
        double maximo = 0;
        double minimo = 5001;

        int bajas = 0;
        int medias = 0;
        int altas = 0;
        int muyAltas = 0;
        int especiales = 0;
        int rechazados = 0;

        boolean hayResultados = false;

        do {
            System.out.println("\n===== SISTEMA DE CONTROL DE VENTAS =====");
            System.out.println("1. Realizar ejecucion");
            System.out.println("2. Consultar resultados");
            System.out.println("3. Finalizar");
            System.out.print("Seleccione una opcion: ");
            opcion = teclado.nextInt();

            if (opcion == 1) {
                System.out.print("Ingrese la cantidad de grupos: ");
                cantidadGrupos = teclado.nextInt();

                while (cantidadGrupos <= 0) {
                    System.out.print("Ingrese una cantidad mayor que cero: ");
                    cantidadGrupos = teclado.nextInt();
                }

                totalesGrupos = new double[cantidadGrupos];
                promediosGrupos = new double[cantidadGrupos];

                totalGeneral = 0;
                maximo = 0;
                minimo = 5001;
                bajas = 0;
                medias = 0;
                altas = 0;
                muyAltas = 0;
                especiales = 0;
                rechazados = 0;

                for (int grupo = 0; grupo < cantidadGrupos; grupo++) {
                    double totalGrupo = 0;

                    System.out.println("\n--- Grupo " + (grupo + 1) + " ---");

                    for (int registro = 1; registro <= 8; registro++) {
                        double venta;

                        System.out.print("Ingrese la venta del vendedor "
                                + registro + ": ");
                        venta = teclado.nextDouble();

                        while (venta < 100 || venta > 5000) {
                            rechazados++;
                            System.out.print("Dato invalido. Ingrese entre 100 y 5000: ");
                            venta = teclado.nextDouble();
                        }

                        totalGrupo += venta;
                        totalGeneral += venta;

                        if (venta < 1000) {
                            bajas++;
                        } else {
                            if (venta < 2500) {
                                medias++;
                            } else {
                                if (venta < 4000) {
                                    altas++;
                                } else {
                                    muyAltas++;
                                }
                            }
                        }

                        if (venta >= 3000) {
                            especiales++;
                        }

                        if (venta > maximo) {
                            maximo = venta;
                        }

                        if (venta < minimo) {
                            minimo = venta;
                        }
                    }

                    totalesGrupos[grupo] = totalGrupo;
                    promediosGrupos[grupo] = totalGrupo / 8;

                    System.out.println("\nInforme parcial del grupo " + (grupo + 1));
                    System.out.println("Total vendido: $" + totalGrupo);
                    System.out.println("Promedio por vendedor: $" + promediosGrupos[grupo]);
                }

                hayResultados = true;

                mostrarResultados(cantidadGrupos, totalesGrupos, promediosGrupos,
                        totalGeneral, maximo, minimo, bajas, medias, altas,
                        muyAltas, especiales, rechazados);

            } else if (opcion == 2) {
                if (hayResultados) {
                    mostrarResultados(cantidadGrupos, totalesGrupos, promediosGrupos,
                            totalGeneral, maximo, minimo, bajas, medias, altas,
                            muyAltas, especiales, rechazados);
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
            double[] totalesGrupos,
            double[] promediosGrupos,
            double totalGeneral,
            double maximo,
            double minimo,
            int bajas,
            int medias,
            int altas,
            int muyAltas,
            int especiales,
            int rechazados) {

        int cantidadRegistros = cantidadGrupos * 8;
        double promedioGeneral = totalGeneral / cantidadRegistros;
        double porcentajeEspeciales = especiales * 100.0 / cantidadRegistros;

        System.out.println("\n===== INFORME GENERAL =====");
        System.out.println("Total vendido: $" + totalGeneral);
        System.out.println("Promedio general: $" + promedioGeneral);
        System.out.println("Venta maxima: $" + maximo);
        System.out.println("Venta minima: $" + minimo);

        System.out.println("\nClasificaciones:");
        System.out.println("Bajas: " + bajas);
        System.out.println("Medias: " + medias);
        System.out.println("Altas: " + altas);
        System.out.println("Muy altas: " + muyAltas);

        System.out.println("Ventas especiales: " + especiales);
        System.out.println("Porcentaje de ventas especiales: "
                + porcentajeEspeciales + "%");
        System.out.println("Registros rechazados: " + rechazados);

        System.out.println("\nComparacion entre grupos:");

        int grupoMayor = 0;
        int grupoMenor = 0;

        for (int grupo = 0; grupo < cantidadGrupos; grupo++) {
            System.out.println("Grupo " + (grupo + 1)
                    + ": total = $" + totalesGrupos[grupo]
                    + ", promedio = $" + promediosGrupos[grupo]);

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