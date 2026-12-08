package EJERICICIOS;

import java.util.Scanner;

public class Ejercicio20 {

    static Scanner teclado = new Scanner(System.in);

    static int gruposGuardados = 0;
    static double[] totales;
    static double[] promedios;
    static double[] maximos;
    static double[] minimos;

    static int rechazadosGuardados;
    static double totalGeneralGuardado;
    static double promedioGeneralGuardado;
    static double maximoGeneralGuardado;
    static double minimoGeneralGuardado;

    public static void main(String[] args) {
        int opcion;

        do {
            System.out.println("\n===== SISTEMA BANCARIO =====");
            System.out.println("1. Procesar datos");
            System.out.println("2. Consultar resultados");
            System.out.println("3. Finalizar");
            System.out.print("Seleccione una opción: ");
            opcion = teclado.nextInt();

            while (opcion < 1 || opcion > 3) {
                System.out.print("Opción incorrecta. Ingrese 1, 2 o 3: ");
                opcion = teclado.nextInt();
            }

            if (opcion == 1) {
                procesar();
            } else if (opcion == 2) {
                consultar();
            } else {
                System.out.println("Programa finalizado.");
            }

        } while (opcion != 3);
    }

    static void procesar() {
        int grupos;

        System.out.print("Ingrese la cantidad de grupos: ");
        grupos = teclado.nextInt();

        while (grupos <= 0) {
            System.out.print("Debe ingresar un número mayor que cero: ");
            grupos = teclado.nextInt();
        }

        gruposGuardados = grupos;
        totales = new double[grupos];
        promedios = new double[grupos];
        maximos = new double[grupos];
        minimos = new double[grupos];

        int rechazados = 0;
        double totalGeneral = 0;
        double maximoGeneral = -1;
        double minimoGeneral = 10001;

        int bajoGeneral = 0;
        int medioGeneral = 0;
        int altoGeneral = 0;
        int muyAltoGeneral = 0;
        int especialesGeneral = 0;

        for (int grupo = 0; grupo < grupos; grupo++) {
            double totalGrupo = 0;
            double maximoGrupo = -1;
            double minimoGrupo = 10001;

            int bajo = 0;
            int medio = 0;
            int alto = 0;
            int muyAlto = 0;
            int especiales = 0;

            System.out.println("\n--- Grupo " + (grupo + 1) + " ---");

            for (int registro = 1; registro <= 8; registro++) {
                double saldo;

                System.out.print("Ingrese el saldo del registro "
                        + registro + ": ");
                saldo = teclado.nextDouble();

                while (saldo < 0 || saldo > 10000) {
                    rechazados++;
                    System.out.print("Saldo inválido. Ingrese de 0 a 10000: ");
                    saldo = teclado.nextDouble();
                }

                totalGrupo += saldo;

                if (saldo > maximoGrupo) {
                    maximoGrupo = saldo;
                }

                if (saldo < minimoGrupo) {
                    minimoGrupo = saldo;
                }

                if (saldo < 1000) {
                    bajo++;
                } else if (saldo < 5000) {
                    medio++;
                } else if (saldo < 8000) {
                    alto++;
                } else {
                    muyAlto++;
                }

                if (saldo >= 9000) {
                    especiales++;
                }
            }

            double promedioGrupo = totalGrupo / 8;

            totales[grupo] = totalGrupo;
            promedios[grupo] = promedioGrupo;
            maximos[grupo] = maximoGrupo;
            minimos[grupo] = minimoGrupo;

            totalGeneral += totalGrupo;

            if (maximoGrupo > maximoGeneral) {
                maximoGeneral = maximoGrupo;
            }

            if (minimoGrupo < minimoGeneral) {
                minimoGeneral = minimoGrupo;
            }

            bajoGeneral += bajo;
            medioGeneral += medio;
            altoGeneral += alto;
            muyAltoGeneral += muyAlto;
            especialesGeneral += especiales;

            System.out.println("\nInforme parcial del grupo " + (grupo + 1));
            System.out.printf("Total: $%.2f%n", totalGrupo);
            System.out.printf("Promedio: $%.2f%n", promedioGrupo);
            System.out.printf("Máximo: $%.2f%n", maximoGrupo);
            System.out.printf("Mínimo: $%.2f%n", minimoGrupo);
            System.out.println("Bajo: " + bajo);
            System.out.println("Medio: " + medio);
            System.out.println("Alto: " + alto);
            System.out.println("Muy alto: " + muyAlto);
            System.out.println("Especiales (saldo >= $9000): " + especiales);
        }

        int cantidadRegistros = grupos * 8;
        double promedioGeneral = totalGeneral / cantidadRegistros;

        rechazadosGuardados = rechazados;
        totalGeneralGuardado = totalGeneral;
        promedioGeneralGuardado = promedioGeneral;
        maximoGeneralGuardado = maximoGeneral;
        minimoGeneralGuardado = minimoGeneral;

        System.out.println("\n===== INFORME GENERAL =====");
        System.out.printf("Total general: $%.2f%n", totalGeneral);
        System.out.printf("Promedio general: $%.2f%n", promedioGeneral);
        System.out.printf("Máximo general: $%.2f%n", maximoGeneral);
        System.out.printf("Mínimo general: $%.2f%n", minimoGeneral);
        System.out.println("Registros procesados: " + cantidadRegistros);
        System.out.println("Datos inválidos ingresados: " + rechazados);
        System.out.println("Clasificación baja: " + bajoGeneral);
        System.out.println("Clasificación media: " + medioGeneral);
        System.out.println("Clasificación alta: " + altoGeneral);
        System.out.println("Clasificación muy alta: " + muyAltoGeneral);
        System.out.println("Registros especiales: " + especialesGeneral);

        double porcentajeEspeciales =
                (especialesGeneral * 100.0) / cantidadRegistros;
        System.out.printf("Porcentaje de especiales: %.2f%%%n",
                porcentajeEspeciales);

        System.out.println("\n===== COMPARACIÓN DE GRUPOS =====");
        for (int i = 0; i < grupos; i++) {
            System.out.printf("Grupo %d: total $%.2f, promedio $%.2f%n",
                    i + 1, totales[i], promedios[i]);
        }

        int grupoMayor = 0;
        int grupoMenor = 0;

        for (int i = 1; i < grupos; i++) {
            if (totales[i] > totales[grupoMayor]) {
                grupoMayor = i;
            }
            if (totales[i] < totales[grupoMenor]) {
                grupoMenor = i;
            }
        }

        System.out.println("Mayor total: Grupo " + (grupoMayor + 1));
        System.out.println("Menor total: Grupo " + (grupoMenor + 1));
    }

    static void consultar() {
        if (gruposGuardados == 0) {
            System.out.println("Todavía no existen resultados para consultar.");
            return;
        }

        System.out.println("\n===== RESULTADOS GUARDADOS =====");
        for (int i = 0; i < gruposGuardados; i++) {
            System.out.printf("Grupo %d: total $%.2f, promedio $%.2f, "
                    + "máximo $%.2f, mínimo $%.2f%n",
                    i + 1, totales[i], promedios[i], maximos[i], minimos[i]);
        }

        System.out.printf("Total general: $%.2f%n", totalGeneralGuardado);
        System.out.printf("Promedio general: $%.2f%n", promedioGeneralGuardado);
        System.out.printf("Máximo general: $%.2f%n", maximoGeneralGuardado);
        System.out.printf("Mínimo general: $%.2f%n", minimoGeneralGuardado);
        System.out.println("Datos inválidos ingresados: " + rechazadosGuardados);
    }
}