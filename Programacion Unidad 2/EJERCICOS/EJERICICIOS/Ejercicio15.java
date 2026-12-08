package EJERICICIOS;

import java.util.Scanner;

public class Ejercicio15 {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int opcion;
        int cantidad = 0;
        int total = 0;
        int validos = 0;
        int rechazados = 0;
        int intentos = 0;
        int bajo = 0;
        int medio = 0;
        int alto = 0;
        int excelente = 0;
        int especiales = 0;
        int numeroGrupos = 0;
        double nivel;
        double suma = 0;
        double promedioGeneral = 0;
        double mayor = 0;
        double menor = 0;

        double porcentaje = 0;
        double porcentajeRechazados = 0;

        int grupoMayor = 0;
        int grupoMenor = 0;

        // Arreglos para guardar los resultados de cada grupo
        double[] sumasGrupos = new double[1];
        double[] promediosGrupos = new double[1];
        double[] maximosGrupos = new double[1];
        double[] minimosGrupos = new double[1];

        int[] cantidadGrupos = new int[1];

        boolean hayResultados = false;

        do {

            System.out.println("\n===== SISTEMA DE ADMINISTRACION DE ACADEMIA =====");
            System.out.println("1. Procesar participantes");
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

                    bajo = 0;
                    medio = 0;
                    alto = 0;
                    excelente = 0;
                    especiales = 0;

                    mayor = 0;
                    menor = 0;

                    System.out.print("Ingrese la cantidad de participantes: ");
                    cantidad = entrada.nextInt();

                    while (cantidad <= 0) {

                        System.out.print("Ingrese una cantidad mayor que cero: ");
                        cantidad = entrada.nextInt();

                    }

                    // Calcular la cantidad de grupos
                    numeroGrupos = (cantidad + 7) / 8;

                    // Crear arreglos del tamaño necesario
                    sumasGrupos = new double[numeroGrupos];
                    promediosGrupos = new double[numeroGrupos];
                    maximosGrupos = new double[numeroGrupos];
                    minimosGrupos = new double[numeroGrupos];

                    cantidadGrupos = new int[numeroGrupos];

                    // Recorrer los grupos
                    for (int i = 0; i < numeroGrupos; i++) {

                        double sumaGrupo = 0;
                        double mayorGrupo = 0;
                        double menorGrupo = 0;

                        int registrosGrupo = 0;

                        System.out.println("\n===== GRUPO " + (i + 1) + " =====");

                        // Recorrer los participantes del grupo
                        for (int j = 1; j <= 8 && total < cantidad; j++) {

                            System.out.print("Ingrese el nivel alcanzado: ");
                            nivel = entrada.nextDouble();

                            // Validar el nivel
                            while (nivel < 0 || nivel > 100) {

                                rechazados++;
                                intentos++;

                                System.out.println("Nivel invalido.");
                                System.out.print("Ingrese nuevamente: ");

                                nivel = entrada.nextDouble();

                            }

                            intentos++;

                            total++;
                            validos++;
                            registrosGrupo++;

                            // Acumuladores generales y del grupo
                            suma += nivel;
                            sumaGrupo += nivel;

                            // Identificar maximo y minimo general
                            if (validos == 1) {

                                mayor = nivel;
                                menor = nivel;

                            } else {

                                if (nivel > mayor) {
                                    mayor = nivel;
                                }

                                if (nivel < menor) {
                                    menor = nivel;
                                }

                            }

                            // Identificar maximo y minimo del grupo
                            if (registrosGrupo == 1) {

                                mayorGrupo = nivel;
                                menorGrupo = nivel;

                            } else {

                                if (nivel > mayorGrupo) {
                                    mayorGrupo = nivel;
                                }

                                if (nivel < menorGrupo) {
                                    menorGrupo = nivel;
                                }

                            }

                            // Clasificacion anidada
                            int categoria;

                            if (nivel < 60) {

                                categoria = 1;

                                if (nivel < 30) {
                                    System.out.println("Nivel muy bajo");
                                } else {
                                    System.out.println("Nivel bajo");
                                }

                            } else if (nivel < 80) {

                                categoria = 2;

                            } else if (nivel < 90) {

                                categoria = 3;

                            } else {

                                categoria = 4;

                            }

                            // Clasificacion multiple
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

                            // Condicion especial
                            if (nivel >= 80) {

                                especiales++;
                                System.out.println("Cumple condicion especial");

                            }

                            if (nivel == 100) {

                                System.out.println("Nivel maximo alcanzado");

                            }

                        }

                        // Guardar resultados del grupo
                        sumasGrupos[i] = sumaGrupo;
                        cantidadGrupos[i] = registrosGrupo;

                        promediosGrupos[i] = sumaGrupo / registrosGrupo;

                        maximosGrupos[i] = mayorGrupo;
                        minimosGrupos[i] = menorGrupo;

                        // Informe parcial
                        System.out.println("\n----- INFORME DEL GRUPO " + (i + 1) + " -----");

                        System.out.println("Participantes: " + registrosGrupo);
                        System.out.println("Suma de niveles: " + sumaGrupo);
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

                    System.out.println("Suma general: " + suma);
                    System.out.println("Promedio general: " + promedioGeneral);

                    System.out.println("Mayor nivel: " + mayor);
                    System.out.println("Menor nivel: " + menor);

                    System.out.println("\n===== CLASIFICACIONES =====");

                    System.out.println("Nivel bajo: " + bajo);
                    System.out.println("Nivel medio: " + medio);
                    System.out.println("Nivel alto: " + alto);
                    System.out.println("Nivel excelente: " + excelente);

                    System.out.println("Condiciones especiales: " + especiales);

                    System.out.println("Porcentaje de nivel alto o excelente: "
                            + porcentaje + "%");

                    System.out.println("Porcentaje de rechazados: "
                            + porcentajeRechazados + "%");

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

                        System.out.println("Suma general: " + suma);
                        System.out.println("Promedio general: " + promedioGeneral);

                        System.out.println("Mayor nivel: " + mayor);
                        System.out.println("Menor nivel: " + menor);

                        for (int i = 0; i < numeroGrupos; i++) {

                            System.out.println("\nGrupo " + (i + 1));

                            System.out.println("Participantes: " + cantidadGrupos[i]);
                            System.out.println("Suma: " + sumasGrupos[i]);
                            System.out.println("Promedio: " + promediosGrupos[i]);

                            System.out.println("Mayor: " + maximosGrupos[i]);
                            System.out.println("Menor: " + minimosGrupos[i]);

                        }

                    } else {

                        System.out.println("Primero debe procesar participantes.");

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
