package EJERICICIOS;

import java.util.Scanner;

public class Ejercicio8 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int cantidad, total, validos, rechazados;
        int grupo, j, categoria;
        int bajo, medio, alto, excelente;
        int registros_grupo;

        double total_vendido, suma, suma_grupo;
        double promedio, promedio_grupo;
        double mayor, menor;

        String clasificacion_final;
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

            System.out.print("Ingrese la cantidad de vendedores: ");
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

                    System.out.print("Ingrese el total vendido: ");
                    total_vendido = entrada.nextDouble();

                    while (total_vendido < 100 || total_vendido > 5000) {

                        rechazados++;

                        System.out.println("Dato invalido.");
                        System.out.print("Ingrese nuevamente: ");
                        total_vendido = entrada.nextDouble();
                    }

                    total++;
                    validos++;

                    suma += total_vendido;
                    suma_grupo += total_vendido;
                    registros_grupo++;

                    if (validos == 1) {

                        mayor = total_vendido;
                        menor = total_vendido;

                    } else {

                        if (total_vendido > mayor) {
                            mayor = total_vendido;
                        }

                        if (total_vendido < menor) {
                            menor = total_vendido;
                        }
                    }

                    if (total_vendido < 1000) {

                        categoria = 1;

                        if (total_vendido < 500) {
                            System.out.println("Venta muy baja");
                        } else {
                            System.out.println("Venta baja");
                        }

                    } else if (total_vendido < 2500) {

                        categoria = 2;

                    } else if (total_vendido < 4000) {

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
                System.out.println("Vendedores del grupo: " + registros_grupo);

                promedio_grupo = suma_grupo / registros_grupo;

                System.out.println("Promedio del grupo: " + promedio_grupo);
            }

            promedio = suma / validos;

            System.out.println("\n----- REPORTE FINAL -----");
            System.out.println("Total procesado: " + total);
            System.out.println("Registros validos: " + validos);
            System.out.println("Registros rechazados: " + rechazados);
            System.out.println("Suma de ventas: " + suma);
            System.out.println("Promedio: " + promedio);
            System.out.println("Mayor venta: " + mayor);
            System.out.println("Menor venta: " + menor);

            System.out.println("\n----- CLASIFICACIONES -----");
            System.out.println("Bajo: " + bajo);
            System.out.println("Medio: " + medio);
            System.out.println("Alto: " + alto);
            System.out.println("Excelente: " + excelente);

            if (promedio < 1000) {

                clasificacion_final = "BAJO";

            } else if (promedio < 2500) {

                clasificacion_final = "MEDIO";

            } else if (promedio < 4000) {

                clasificacion_final = "ALTO";

            } else {

                clasificacion_final = "EXCELENTE";
            }

            System.out.println("Clasificacion final: " + clasificacion_final);

            System.out.print("\nDesea repetir la operacion? (si/no): ");
            repetir = entrada.next();

        } while (repetir.equalsIgnoreCase("si"));

        entrada.close();
    }
}
