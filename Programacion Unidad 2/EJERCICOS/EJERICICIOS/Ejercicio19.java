package EJERICICIOS;

import java.util.Scanner;

public class Ejercicio19 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int opcion;
        int cantidadGrupos = 0;

        int[] totalesGrupos = new int[0];
        double[] promediosGrupos = new double[0];

        int totalGeneral = 0;
        int maximo = -1;
        int minimo = 1001;

        int agotados = 0;
        int bajos = 0;
        int normales = 0;
        int altos = 0;
        int criticos = 0;
        int rechazados = 0;

        boolean hayResultados = false;

        do {
            System.out.println("\n===== SISTEMA DE ADMINISTRACION DE INVENTARIO =====");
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

                totalesGrupos = new int[cantidadGrupos];
                promediosGrupos = new double[cantidadGrupos];

                totalGeneral = 0;
                maximo = -1;
                minimo = 1001;
                agotados = 0;
                bajos = 0;
                normales = 0;
                altos = 0;
                criticos = 0;
                rechazados = 0;

                for (int grupo = 0; grupo < cantidadGrupos; grupo++) {
                    int totalGrupo = 0;

                    System.out.println("\n--- Grupo " + (grupo + 1) + " ---");

                    for (int registro = 1; registro <= 8; registro++) {
                        int stock;

                        System.out.print("Ingrese el stock del producto "
                                + registro + ": ");
                        stock = teclado.nextInt();

                        while (stock < 0 || stock > 1000) {
                            rechazados++;
                            System.out.print("Dato invalido. Ingrese entre 0 y 1000: ");
                            stock = teclado.nextInt();
                        }

                        totalGrupo += stock;
                        totalGeneral += stock;

                        if (stock == 0) {
                            agotados++;
                        } else {
                            if (stock <= 100) {
                                bajos++;
                            } else {
                                if (stock <= 500) {
                                    normales++;
                                } else {
                                    altos++;
                                }
                            }
                        }

                        if (stock <= 50) {
                            criticos++;
                        }

                        if (stock > maximo) {
                            maximo = stock;
                        }

                        if (stock < minimo) {
                            minimo = stock;
                        }
                    }

                    totalesGrupos[grupo] = totalGrupo;
                    promediosGrupos[grupo] = totalGrupo / 8.0;

                    System.out.println("\nInforme parcial del grupo " + (grupo + 1));
                    System.out.println("Total de unidades: " + totalGrupo);
                    System.out.println("Promedio por producto: " + promediosGrupos[grupo]);
                }

                hayResultados = true;

                mostrarResultados(cantidadGrupos, totalesGrupos, promediosGrupos,
                        totalGeneral, maximo, minimo, agotados, bajos, normales,
                        altos, criticos, rechazados);

            } else if (opcion == 2) {
                if (hayResultados) {
                    mostrarResultados(cantidadGrupos, totalesGrupos, promediosGrupos,
                            totalGeneral, maximo, minimo, agotados, bajos, normales,
                            altos, criticos, rechazados);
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
            int agotados,
            int bajos,
            int normales,
            int altos,
            int criticos,
            int rechazados) {

        int cantidadRegistros = cantidadGrupos * 8;
        double promedioGeneral = totalGeneral / (double) cantidadRegistros;
        double porcentajeCriticos = criticos * 100.0 / cantidadRegistros;

        System.out.println("\n===== INFORME GENERAL =====");
        System.out.println("Total de unidades: " + totalGeneral);
        System.out.println("Promedio general: " + promedioGeneral);
        System.out.println("Stock maximo: " + maximo);
        System.out.println("Stock minimo: " + minimo);

        System.out.println("\nClasificaciones:");
        System.out.println("Agotados: " + agotados);
        System.out.println("Stock bajo: " + bajos);
        System.out.println("Stock normal: " + normales);
        System.out.println("Stock alto: " + altos);

        System.out.println("Productos criticos: " + criticos);
        System.out.println("Porcentaje de productos criticos: "
                + porcentajeCriticos + "%");
        System.out.println("Registros rechazados: " + rechazados);

        System.out.println("\nComparacion entre grupos:");

        int grupoMayor = 0;
        int grupoMenor = 0;

        for (int grupo = 0; grupo < cantidadGrupos; grupo++) {
            System.out.println("Grupo " + (grupo + 1)
                    + ": total = " + totalesGrupos[grupo]
                    + ", promedio = " + promediosGrupos[grupo]);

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