package EJERICICIOS;


import java.util.Scanner;

public class Ejercicio9 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int cantidad, total, validos, rechazados;
        int grupo, j, stock, categoria;
        int bajo, medio, alto, excelente;
        int registros_grupo;

        int suma, suma_grupo, mayor, menor;

        double promedio, promedio_grupo;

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

            System.out.print("Ingrese la cantidad de productos: ");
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

                    System.out.print("Ingrese el stock del producto: ");
                    stock = entrada.nextInt();

                    while (stock < 0 || stock > 1000) {

                        rechazados++;

                        System.out.println("Dato invalido.");
                        System.out.print("Ingrese nuevamente: ");
                        stock = entrada.nextInt();
                    }

                    total++;
                    validos++;

                    suma += stock;
                    suma_grupo += stock;
                    registros_grupo++;

                    if (validos == 1) {

                        mayor = stock;
                        menor = stock;

                    } else {

                        if (stock > mayor) {
                            mayor = stock;
                        }

                        if (stock < menor) {
                            menor = stock;
                        }
                    }

                    if (stock < 100) {

                        categoria = 1;

                        if (stock == 0) {
                            System.out.println("Producto sin existencias");
                        } else {
                            System.out.println("Producto con pocas existencias");
                        }

                    } else if (stock < 400) {

                        categoria = 2;

                    } else if (stock < 700) {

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
                System.out.println("Productos del grupo: " + registros_grupo);

                promedio_grupo = (double) suma_grupo / registros_grupo;

                System.out.println("Promedio del grupo: " + promedio_grupo);
            }

            promedio = (double) suma / validos;

            System.out.println("\n----- REPORTE FINAL -----");
            System.out.println("Total procesado: " + total);
            System.out.println("Registros validos: " + validos);
            System.out.println("Registros rechazados: " + rechazados);
            System.out.println("Suma de stock: " + suma);
            System.out.println("Promedio: " + promedio);
            System.out.println("Mayor stock: " + mayor);
            System.out.println("Menor stock: " + menor);

            System.out.println("\n----- CLASIFICACIONES -----");
            System.out.println("Bajo: " + bajo);
            System.out.println("Medio: " + medio);
            System.out.println("Alto: " + alto);
            System.out.println("Excelente: " + excelente);

            if (promedio < 100) {

                clasificacion_final = "BAJO";

            } else if (promedio < 400) {

                clasificacion_final = "MEDIO";

            } else if (promedio < 700) {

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
