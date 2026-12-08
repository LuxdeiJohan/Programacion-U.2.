package EJERICICIOS;

import java.util.Scanner;

public class Ejercicio10 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int cantidad, total, validos, rechazados;
        int grupo, j, categoria;
        int bajo, medio, alto, excelente;
        int registros_grupo;

        double saldo, suma, suma_grupo;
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

            System.out.print("Ingrese la cantidad de clientes: ");
            cantidad = entrada.nextInt();

            while (cantidad <= 0) {
                System.out.print("Ingrese una cantidad mayor que cero: ");
                cantidad = entrada.nextInt();
            }

            for (grupo = 1; grupo <= cantidad; grupo += 8) {

                suma_grupo = 0;
                registros_grupo = 0;

                System.out.println("\nGrupo " + ((grupo - 1) / 8 + 1));

                for (j = 1; j <= 8 && total < cantidad; j++) {

                    System.out.print("Ingrese el saldo del cliente: ");
                    saldo = entrada.nextDouble();

                    while (saldo < 0 || saldo > 10000) {

                        rechazados++;

                        System.out.println("Dato invalido.");
                        System.out.print("Ingrese nuevamente: ");
                        saldo = entrada.nextDouble();
                    }

                    total++;
                    validos++;

                    suma += saldo;
                    suma_grupo += saldo;
                    registros_grupo++;

                    if (validos == 1) {

                        mayor = saldo;
                        menor = saldo;

                    } else {

                        if (saldo > mayor) {
                            mayor = saldo;
                        }

                        if (saldo < menor) {
                            menor = saldo;
                        }
                    }

                    if (saldo < 1000) {

                        categoria = 1;

                        if (saldo == 0) {
                            System.out.println("Cliente sin saldo");
                        } else {
                            System.out.println("Cliente con saldo bajo");
                        }

                    } else if (saldo < 4000) {

                        categoria = 2;

                    } else if (saldo < 7000) {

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
                System.out.println("Clientes del grupo: " + registros_grupo);

                promedio_grupo = suma_grupo / registros_grupo;

                System.out.println("Promedio del grupo: " + promedio_grupo);
            }

            promedio = suma / validos;

            System.out.println("\n----- REPORTE FINAL -----");
            System.out.println("Total procesado: " + total);
            System.out.println("Registros validos: " + validos);
            System.out.println("Registros rechazados: " + rechazados);
            System.out.println("Suma de saldos: " + suma);
            System.out.println("Promedio: " + promedio);
            System.out.println("Mayor saldo: " + mayor);
            System.out.println("Menor saldo: " + menor);

            System.out.println("\n----- CLASIFICACIONES -----");
            System.out.println("Bajo: " + bajo);
            System.out.println("Medio: " + medio);
            System.out.println("Alto: " + alto);
            System.out.println("Excelente: " + excelente);

            if (promedio < 1000) {

                clasificacion_final = "BAJO";

            } else if (promedio < 4000) {

                clasificacion_final = "MEDIO";

            } else if (promedio < 7000) {

                clasificacion_final = "ALTO";

            } else {

                clasificacion_final = "EXCELENTE";
            }

            System.out.println("Clasificacion final: " + clasificacion_final);

            System.out.print("\nDesea repetir la operacion? (si/no): ");
            repetir = entrada.next();

        } while (repetir.equalsIgnoreCase("si"));

        
    }
}
