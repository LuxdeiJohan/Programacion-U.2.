
package EJERICICIOS;

import java.util.Scanner;

public class Ejercicio7 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int cantidad, total, validos, rechazados;
        int grupo, j, categoria;
        int bajo, medio, alto, excelente;
        int registros_grupo;

        double promedio_estudiante;
        double suma, suma_grupo;
        double promedio_general, mayor, menor;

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

            System.out.print("Ingrese la cantidad de estudiantes: ");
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

                    System.out.print("Ingrese el promedio del estudiante: ");
                    promedio_estudiante = entrada.nextDouble();

                    while (promedio_estudiante < 0 ||
                           promedio_estudiante > 100) {

                        rechazados++;

                        System.out.println("Promedio invalido.");
                        System.out.print("Ingrese nuevamente: ");
                        promedio_estudiante = entrada.nextDouble();
                    }

                    total++;
                    validos++;

                    suma += promedio_estudiante;
                    suma_grupo += promedio_estudiante;
                    registros_grupo++;

                    if (validos == 1) {
                        mayor = promedio_estudiante;
                        menor = promedio_estudiante;
                    } else {
                        if (promedio_estudiante > mayor) {
                            mayor = promedio_estudiante;
                        }

                        if (promedio_estudiante < menor) {
                            menor = promedio_estudiante;
                        }
                    }

                    if (promedio_estudiante < 60) {
                        categoria = 1;

                        if (promedio_estudiante < 30) {
                            System.out.println("Promedio muy bajo");
                        } else {
                            System.out.println("Promedio bajo");
                        }

                    } else if (promedio_estudiante < 80) {
                        categoria = 2;
                    } else if (promedio_estudiante < 90) {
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

                    if (promedio_estudiante >= 60) {
                        System.out.println("Estudiante aprobado");
                    } else {
                        System.out.println("Estudiante no aprobado");
                    }
                }

                System.out.println("Suma del grupo: " + suma_grupo);
                System.out.println("Estudiantes del grupo: " + registros_grupo);
                System.out.println("Promedio del grupo: "
                        + suma_grupo / registros_grupo);
            }

            promedio_general = suma / validos;

            System.out.println("\n----- REPORTE FINAL -----");
            System.out.println("Total procesado: " + total);
            System.out.println("Registros validos: " + validos);
            System.out.println("Registros rechazados: " + rechazados);
            System.out.println("Suma de promedios: " + suma);
            System.out.println("Promedio general: " + promedio_general);
            System.out.println("Mayor promedio: " + mayor);
            System.out.println("Menor promedio: " + menor);

            System.out.println("\n----- CLASIFICACIONES -----");
            System.out.println("Bajo: " + bajo);
            System.out.println("Medio: " + medio);
            System.out.println("Alto: " + alto);
            System.out.println("Excelente: " + excelente);

            if (promedio_general < 60) {
                System.out.println("Clasificacion final: BAJO");
            } else if (promedio_general < 80) {
                System.out.println("Clasificacion final: MEDIO");
            } else if (promedio_general < 90) {
                System.out.println("Clasificacion final: ALTO");
            } else {
                System.out.println("Clasificacion final: EXCELENTE");
            }

            System.out.print("\nDesea repetir la operacion? (si/no): ");
            repetir = entrada.next();

        } while (repetir.equalsIgnoreCase("si"));

        entrada.close();
    }
}


