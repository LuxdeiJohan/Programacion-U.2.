package EJERICICIOS;

import java.util.Scanner;

public class Ejercicio17 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int opcion;
        int cantidadGrupos = 0;

        double[] totalesGrupos = new double[0];
        double[] promediosGrupos = new double[0];

        double totalGeneral = 0;
        double maximo = -1;
        double minimo = 101;

        int bajos = 0;
        int medios = 0;
        int altos = 0;
        int excelentes = 0;
        int especiales = 0;
        int rechazados = 0;

        boolean hayResultados = false;

        do {
            System.out.println("\n===== SISTEMA DE CALIFICACIONES =====");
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
                maximo = -1;
                minimo = 101;
                bajos = 0;
                medios = 0;
                altos = 0;
                excelentes = 0;
                especiales = 0;
                rechazados = 0;

                for (int grupo = 0; grupo < cantidadGrupos; grupo++) {
                    double totalGrupo = 0;

                    System.out.println("\n--- Grupo " + (grupo + 1) + " ---");

                    for (int registro = 1; registro <= 8; registro++) {
                        double promedio;

                        System.out.print("Ingrese el promedio del estudiante "
                                + registro + ": ");
                        promedio = teclado.nextDouble();

                        while (promedio < 0 || promedio > 100) {
                            rechazados++;
                            System.out.print("Dato invalido. Ingrese de 0 a 100: ");
                            promedio = teclado.nextDouble();
                        }

                        totalGrupo += promedio;
                        totalGeneral += promedio;

                        if (promedio <= 59) {
                            bajos++;
                        } else {
                            if (promedio <= 79) {
                                medios++;
                            } else {
                                if (promedio <= 89) {
                                    altos++;
                                } else {
                                    excelentes++;
                                }
                            }
                        }

                        if (promedio >= 80) {
                            especiales++;
                        }

                        if (promedio > maximo) {
                            maximo = promedio;
                        }

                        if (promedio < minimo) {
                            minimo = promedio;
                        }
                    }

                    totalesGrupos[grupo] = totalGrupo;
                    promediosGrupos[grupo] = totalGrupo / 8;

                    System.out.println("\nInforme parcial del grupo " + (grupo + 1));
                    System.out.println("Total de calificaciones: " + totalGrupo);
                    System.out.println("Promedio del grupo: " + promediosGrupos[grupo]);
                }

                hayResultados = true;

                mostrarResultados(cantidadGrupos, totalesGrupos, promediosGrupos,
                        totalGeneral, maximo, minimo, bajos, medios, altos,
                        excelentes, especiales, rechazados);

            } else if (opcion == 2) {
                if (hayResultados) {
                    mostrarResultados(cantidadGrupos, totalesGrupos, promediosGrupos,
                            totalGeneral, maximo, minimo, bajos, medios, altos,
                            excelentes, especiales, rechazados);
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
            int bajos,
            int medios,
            int altos,
            int excelentes,
            int especiales,
            int rechazados) {

        int cantidadRegistros = cantidadGrupos * 8;
        double promedioGeneral = totalGeneral / cantidadRegistros;
        double porcentajeEspeciales = especiales * 100.0 / cantidadRegistros;

        System.out.println("\n===== INFORME GENERAL =====");
        System.out.println("Total de calificaciones: " + totalGeneral);
        System.out.println("Promedio general: " + promedioGeneral);
        System.out.println("Maximo: " + maximo);
        System.out.println("Minimo: " + minimo);

        System.out.println("\nClasificaciones:");
        System.out.println("Bajos: " + bajos);
        System.out.println("Medios: " + medios);
        System.out.println("Altos: " + altos);
        System.out.println("Excelentes: " + excelentes);

        System.out.println("Calificaciones especiales: " + especiales);
        System.out.println("Porcentaje de especiales: " + porcentajeEspeciales + "%");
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