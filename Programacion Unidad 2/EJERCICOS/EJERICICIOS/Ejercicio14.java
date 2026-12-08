package EJERICICIOS;

import java.util.Scanner;

public class Ejercicio14 {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int opcion;
        int cantidad = 0;
        int total = 0;
        int validos = 0;
        int rechazados = 0;
        int intentos = 0;

        int pequenas = 0;
        int medianas = 0;
        int grandes = 0;
        int especiales = 0;

        int numeroGrupos = 0;

        double tasaIVA = 0.15;

        double importe;
        double iva;
        double totalFactura;

        double suma = 0;
        double sumaIVA = 0;
        double sumaTotal = 0;

        double promedioGeneral = 0;
        double mayor = 0;
        double menor = 0;

        double porcentaje = 0;
        double porcentajeRechazados = 0;

        int grupoMayor = 0;
        int grupoMenor = 0;

        // Arreglos para guardar resultados de cada grupo
        double[] sumasGrupos = new double[1];
        double[] ivasGrupos = new double[1];
        double[] totalesGrupos = new double[1];
        double[] promediosGrupos = new double[1];
        double[] maximosGrupos = new double[1];
        double[] minimosGrupos = new double[1];

        int[] cantidadGrupos = new int[1];

        boolean hayResultados = false;

        do {

            System.out.println("\n===== SISTEMA DE FACTURACION =====");
            System.out.println("1. Procesar facturas");
            System.out.println("2. Consultar resultados");
            System.out.println("3. Salir");

            System.out.print("Seleccione una opcion: ");
            opcion = entrada.nextInt();

            switch (opcion) {

                case 1:

                    // Reiniciar los acumuladores
                    total = 0;
                    validos = 0;
                    rechazados = 0;
                    intentos = 0;

                    suma = 0;
                    sumaIVA = 0;
                    sumaTotal = 0;

                    pequenas = 0;
                    medianas = 0;
                    grandes = 0;
                    especiales = 0;

                    mayor = 0;
                    menor = 0;

                    System.out.print("Ingrese la cantidad de facturas: ");
                    cantidad = entrada.nextInt();

                    while (cantidad <= 0) {

                        System.out.print("Ingrese una cantidad mayor que cero: ");
                        cantidad = entrada.nextInt();

                    }

                    // Calcular la cantidad de grupos
                    numeroGrupos = (cantidad + 7) / 8;

                    // Crear arreglos del tamaño necesario
                    sumasGrupos = new double[numeroGrupos];
                    ivasGrupos = new double[numeroGrupos];
                    totalesGrupos = new double[numeroGrupos];
                    promediosGrupos = new double[numeroGrupos];
                    maximosGrupos = new double[numeroGrupos];
                    minimosGrupos = new double[numeroGrupos];

                    cantidadGrupos = new int[numeroGrupos];

                    // Recorrer los grupos
                    for (int i = 0; i < numeroGrupos; i++) {

                        double sumaGrupo = 0;
                        double ivaGrupo = 0;
                        double totalGrupo = 0;

                        double mayorGrupo = 0;
                        double menorGrupo = 0;

                        int registrosGrupo = 0;

                        System.out.println("\n===== GRUPO " + (i + 1) + " =====");

                        // Recorrer las facturas del grupo
                        for (int j = 1; j <= 8 && total < cantidad; j++) {

                            System.out.print("Ingrese el importe: ");
                            importe = entrada.nextDouble();

                            // Validar el importe
                            while (importe < 1 || importe > 10000) {

                                rechazados++;
                                intentos++;

                                System.out.println("Importe invalido.");
                                System.out.print("Ingrese nuevamente: ");

                                importe = entrada.nextDouble();

                            }

                            intentos++;

                            total++;
                            validos++;
                            registrosGrupo++;

                            // Calcular IVA y total
                            iva = importe * tasaIVA;
                            totalFactura = importe + iva;

                            // Acumuladores generales
                            suma += importe;
                            sumaIVA += iva;
                            sumaTotal += totalFactura;

                            // Acumuladores del grupo
                            sumaGrupo += importe;
                            ivaGrupo += iva;
                            totalGrupo += totalFactura;

                            // Identificar maximo y minimo general
                            if (validos == 1) {

                                mayor = importe;
                                menor = importe;

                            } else {

                                if (importe > mayor) {
                                    mayor = importe;
                                }

                                if (importe < menor) {
                                    menor = importe;
                                }

                            }

                            // Identificar maximo y minimo del grupo
                            if (registrosGrupo == 1) {

                                mayorGrupo = importe;
                                menorGrupo = importe;

                            } else {

                                if (importe > mayorGrupo) {
                                    mayorGrupo = importe;
                                }

                                if (importe < menorGrupo) {
                                    menorGrupo = importe;
                                }

                            }

                            // Clasificacion de las facturas
                            int categoria;

                            if (importe < 1000) {

                                categoria = 1;

                                if (importe < 500) {
                                    System.out.println("Factura pequena");
                                } else {
                                    System.out.println("Factura pequena alta");
                                }

                            } else if (importe < 5000) {

                                categoria = 2;

                            } else {

                                categoria = 3;

                            }

                            // Condicional multiple
                            switch (categoria) {

                                case 1:
                                    pequenas++;
                                    System.out.println("Clasificacion: PEQUENA");
                                    break;

                                case 2:
                                    medianas++;
                                    System.out.println("Clasificacion: MEDIANA");
                                    break;

                                case 3:
                                    grandes++;
                                    System.out.println("Clasificacion: GRANDE");
                                    break;

                            }

                            // Condicion especial
                            if (importe >= 5000) {

                                especiales++;
                                System.out.println("Factura especial");

                            }

                            if (importe == 10000) {

                                System.out.println("Factura maxima");

                            }

                            System.out.println("IVA: " + iva);
                            System.out.println("Total de factura: " + totalFactura);

                        }

                        // Guardar los resultados del grupo
                        sumasGrupos[i] = sumaGrupo;
                        ivasGrupos[i] = ivaGrupo;
                        totalesGrupos[i] = totalGrupo;

                        cantidadGrupos[i] = registrosGrupo;

                        promediosGrupos[i] = sumaGrupo / registrosGrupo;

                        maximosGrupos[i] = mayorGrupo;
                        minimosGrupos[i] = menorGrupo;

                        // Informe parcial
                        System.out.println("\n----- INFORME DEL GRUPO " + (i + 1) + " -----");

                        System.out.println("Facturas: " + registrosGrupo);
                        System.out.println("Importes: " + sumaGrupo);
                        System.out.println("IVA: " + ivaGrupo);
                        System.out.println("Total con IVA: " + totalGrupo);

                        System.out.println("Promedio: " + promediosGrupos[i]);
                        System.out.println("Mayor: " + mayorGrupo);
                        System.out.println("Menor: " + menorGrupo);

                    }

                    // Calcular resultados generales
                    promedioGeneral = suma / validos;

                    porcentaje = especiales * 100.0 / validos;

                    porcentajeRechazados = rechazados * 100.0 / intentos;

                    // Comparar grupos
                    grupoMayor = 0;
                    grupoMenor = 0;

                    for (int i = 1; i < numeroGrupos; i++) {

                        if (promediosGrupos[i] > promediosGrupos[grupoMayor]) {
                            grupoMayor = i;
                        }

                        if (promediosGrupos[i] < promediosGrupos[grupoMenor]) {
                            grupoMenor = i;
                        }

                    }

                    // Informe general
                    System.out.println("\n===== INFORME GENERAL =====");

                    System.out.println("Total procesado: " + total);
                    System.out.println("Registros validos: " + validos);
                    System.out.println("Registros rechazados: " + rechazados);

                    System.out.println("Suma de importes: " + suma);
                    System.out.println("Suma de IVA: " + sumaIVA);
                    System.out.println("Total con IVA: " + sumaTotal);

                    System.out.println("Promedio general: " + promedioGeneral);

                    System.out.println("Mayor importe: " + mayor);
                    System.out.println("Menor importe: " + menor);

                    System.out.println("\n===== CLASIFICACIONES =====");

                    System.out.println("Facturas pequenas: " + pequenas);
                    System.out.println("Facturas medianas: " + medianas);
                    System.out.println("Facturas grandes: " + grandes);

                    System.out.println("Facturas especiales: " + especiales);

                    System.out.println("Porcentaje de facturas grandes: " + porcentaje + "%");

                    System.out.println("Porcentaje de rechazados: " + porcentajeRechazados + "%");

                    // Comparacion de grupos
                    System.out.println("\n===== COMPARACION DE GRUPOS =====");

                    System.out.println("Grupo con mayor promedio: " + (grupoMayor + 1));
                    System.out.println("Promedio: " + promediosGrupos[grupoMayor]);

                    System.out.println("Grupo con menor promedio: " + (grupoMenor + 1));
                    System.out.println("Promedio: " + promediosGrupos[grupoMenor]);

                    hayResultados = true;

                    break;

                case 2:

                    if (hayResultados) {

                        System.out.println("\n===== CONSULTA DE RESULTADOS =====");

                        System.out.println("Total procesado: " + total);
                        System.out.println("Registros validos: " + validos);
                        System.out.println("Registros rechazados: " + rechazados);

                        System.out.println("Suma de importes: " + suma);
                        System.out.println("Suma de IVA: " + sumaIVA);
                        System.out.println("Total con IVA: " + sumaTotal);

                        System.out.println("Promedio general: " + promedioGeneral);

                        System.out.println("Mayor importe: " + mayor);
                        System.out.println("Menor importe: " + menor);

                        for (int i = 0; i < numeroGrupos; i++) {

                            System.out.println("\nGrupo " + (i + 1));

                            System.out.println("Facturas: " + cantidadGrupos[i]);
                            System.out.println("Importes: " + sumasGrupos[i]);
                            System.out.println("IVA: " + ivasGrupos[i]);
                            System.out.println("Total con IVA: " + totalesGrupos[i]);

                            System.out.println("Promedio: " + promediosGrupos[i]);
                            System.out.println("Mayor: " + maximosGrupos[i]);
                            System.out.println("Menor: " + minimosGrupos[i]);

                        }

                    } else {

                        System.out.println("Primero debe procesar facturas.");

                    }

                    break;

                case 3:

                    System.out.println("Finalizando el programa.");

                    break;

                default:

                    System.out.println("Opcion incorrecta.");

            }

        } while (opcion != 3);

    }
}
