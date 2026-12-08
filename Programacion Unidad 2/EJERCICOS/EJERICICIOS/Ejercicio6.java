
package EJERICICIOS;

import java.util.Scanner;

public class Ejercicio6 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int cantidad, total, validos, rechazados;
        int grupo, j, entregas, categoria;
        int bajo, medio, alto, excelente;
        int suma, suma_grupo, mayor, menor;
        int registros_grupo;

        double promedio;

        String repetir;

        do {
            total = 0;
            validos = 0;
            rechazados = 0;
            suma = 0;

            bajo = 0;
            medio = 0;
            alto = 0;
            excelente = 0;

            mayor = 0;
            menor = 0;

            System.out.print("Ingrese la cantidad de repartidores: ");
            cantidad = entrada.nextInt();

            while (cantidad <= 0) {
                System.out.print("Ingrese una cantidad mayor que cero: ");
                cantidad = entrada.nextInt();
            }

            for (grupo = 1; grupo <= cantidad; grupo += 8) {

                suma_grupo = 0;
                registros_grupo = 0;

                System.out.println("\nGrupo " + grupo);

                for (j = 1; j <= 8 && total < cantidad; j++) {

                    System.out.print("Ingrese las entregas realizadas: ");
                    entregas = entrada.nextInt();

                    while (entregas < 0 || entregas > 500) {
                        rechazados++;

                        System.out.println("Dato invalido.");
                        System.out.print("Ingrese nuevamente: ");
                        entregas = entrada.nextInt();
                    }

                    total++;
                    validos++;

                    suma += entregas;
                    suma_grupo += entregas;
                    registros_grupo++;

                    if (validos == 1) {
                        mayor = entregas;
                        menor = entregas;
                    } else {
                        if (entregas > mayor) {
                            mayor = entregas;
                        }

                        if (entregas < menor) {
                            menor = entregas;
                        }
                    }

                    if (entregas < 100) {
                        categoria = 1;

                        if (entregas < 50) {
                            System.out.println("Pocas entregas");
                        } else {
                            System.out.println("Nivel bajo");
                        }

                    } else if (entregas < 250) {
                        categoria = 2;
                    } else if (entregas < 400) {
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
                }

                System.out.println("Suma del grupo: " + suma_grupo);
                System.out.println("Repartidores del grupo: " + registros_grupo);
                System.out.println("Promedio del grupo: "
                        + (double) suma_grupo / registros_grupo);
            }

            promedio = (double) suma / validos;

            System.out.println("\n----- REPORTE FINAL -----");
            System.out.println("Total procesado: " + total);
            System.out.println("Registros validos: " + validos);
            System.out.println("Registros rechazados: " + rechazados);
            System.out.println("Suma de entregas: " + suma);
            System.out.println("Promedio: " + promedio);
            System.out.println("Mayor valor: " + mayor);
            System.out.println("Menor valor: " + menor);

            System.out.println("\n----- CLASIFICACIONES -----");
            System.out.println("Bajo: " + bajo);
            System.out.println("Medio: " + medio);
            System.out.println("Alto: " + alto);
            System.out.println("Excelente: " + excelente);

            if (promedio < 100) {
                System.out.println("Clasificacion final: BAJO");
            } else if (promedio < 250) {
                System.out.println("Clasificacion final: MEDIO");
            } else if (promedio < 400) {
                System.out.println("Clasificacion final: ALTO");
            } else {
                System.out.println("Clasificacion final: EXCELENTE");
            }

            System.out.print("\nDesea repetir la operacion? (si/no): ");
            repetir = entrada.next();

        } while (repetir.equalsIgnoreCase("si"));

    }
}
