package EJERICICIOS;

import java.util.Scanner;

public class Ejercicio13 {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int opcion;
        int cantidad = 0;
        int total = 0;
        int validos = 0;
        int rechazados = 0;
        int intentos = 0;

        int baja = 0;
        int media = 0;
        int alta = 0;
        int muyAlta = 0;
        int especiales = 0;

        double horas;
        double suma = 0;
        double mayor = 0;
        double menor = 0;

        int numeroGrupos = 0;

        double promedioGeneral = 0;
        double porcentaje = 0;
        double porcentajeRechazados = 0;

        // Arreglos para guardar los resultados de cada grupo
        double[] sumasGrupos = new double[1000];
        double[] promediosGrupos = new double[1000];
        double[] maximosGrupos = new double[1000];
        double[] minimosGrupos = new double[1000];

        int[] cantidadGrupos = new int[1000];

        int grupoMayor = 0;
        int grupoMenor = 0;

        boolean hayResultados = false;

        do {

            System.out.println("\n===== SISTEMA DE CONTROL DE ASISTENCIA =====");
            System.out.println("1. Procesar trabajadores");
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

                    baja = 0;
                    media = 0;
                    alta = 0;
                    muyAlta = 0;
                    especiales = 0;

                    mayor = 0;
                    menor = 0;

                    System.out.print("Ingrese la cantidad de trabajadores: ");
                    cantidad = entrada.nextInt();

                    while (cantidad <= 0) {

                        System.out.print("Ingrese una cantidad mayor que cero: ");
                        cantidad = entrada.nextInt();

                    }

                    numeroGrupos = (cantidad + 7) / 8;

                    for (int i = 0; i < numeroGrupos; i++) {

                        double sumaGrupo = 0;
                        double mayorGrupo = 0;
                        double menorGrupo = 0;

                        int registrosGrupo = 0;

                        System.out.println("\n===== GRUPO " + (i + 1) + " =====");

                        for (int j = 1; j <= 8 && total < cantidad; j++) {

                            System.out.print("Ingrese las horas trabajadas: ");
                            horas = entrada.nextDouble();

                            while (horas < 0 || horas > 240) {

                                rechazados++;
                                intentos++;

                                System.out.println("Horas invalidas.");
                                System.out.print("Ingrese nuevamente: ");
                                horas = entrada.nextDouble();

                            }

                            intentos++;

                            total++;
                            validos++;
                            registrosGrupo++;

                            suma += horas;
                            sumaGrupo += horas;

                            // Identificar maximo y minimo general
                            if (validos == 1) {

                                mayor = horas;
                                menor = horas;

                            } else {

                                if (horas > mayor) {
                                    mayor = horas;
                                }

                                if (horas < menor) {
                                    menor = horas;
                                }

                            }

                            // Identificar maximo y minimo del grupo
                            if (registrosGrupo == 1) {

                                mayorGrupo = horas;
                                menorGrupo = horas;

                            } else {

                                if (horas > mayorGrupo) {
                                    mayorGrupo = horas;
                                }

                                if (horas < menorGrupo) {
                                    menorGrupo = horas;
                                }

                            }

                            // Clasificacion anidada
                            int categoria;

                            if (horas < 80) {

                                categoria = 1;

                                if (horas < 40) {
                                    System.out.println("Asistencia muy baja");
                                } else {
                                    System.out.println("Asistencia baja");
                                }

                            } else if (horas < 160) {

                                categoria = 2;

                            } else if (horas < 200) {

                                categoria = 3;

                            } else {

                                categoria = 4;

                            }

                            // Clasificacion multiple
                            switch (categoria) {

                                case 1:
                                    baja++;
                                    System.out.println("Clasificacion: BAJA");
                                    break;

                                case 2:
                                    media++;
                                    System.out.println("Clasificacion: MEDIA");
                                    break;

                                case 3:
                                    alta++;
                                    System.out.println("Clasificacion: ALTA");
                                    break;

                                case 4:
                                    muyAlta++;
                                    System.out.println("Clasificacion: MUY ALTA");
                                    break;

                            }

                            // Condicion especial
                            if (horas >= 160) {

                                especiales++;
                                System.out.println("Cumple condicion especial");

                            }

                            if (horas == 240) {

                                System.out.println("Asistencia maxima");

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
                        System.out.println("Trabajadores: " + registrosGrupo);
                        System.out.println("Suma de horas: " + sumaGrupo);
                        System.out.println("Promedio: " + promediosGrupos[i]);
                        System.out.println("Mayor: " + mayorGrupo);
                        System.out.println("Menor: " + menorGrupo);

                    }

                    // Calcular promedio general
                    promedioGeneral = suma / validos;

                    porcentaje = especiales * 100.0 / validos;

                    porcentajeRechazados = rechazados * 100.0 / intentos;

                    // Identificar grupos con mayor y menor promedio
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

                    System.out.println("Mayor cantidad de horas: " + mayor);
                    System.out.println("Menor cantidad de horas: " + menor);

                    System.out.println("\n===== CLASIFICACIONES =====");

                    System.out.println("Asistencia baja: " + baja);
                    System.out.println("Asistencia media: " + media);
                    System.out.println("Asistencia alta: " + alta);
                    System.out.println("Asistencia muy alta: " + muyAlta);

                    System.out.println("Condiciones especiales: " + especiales);

                    System.out.println("Porcentaje de asistencia alta: " + porcentaje + "%");
                    System.out.println("Porcentaje de rechazados: " + porcentajeRechazados + "%");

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

                        System.out.println("Promedio general: " + promedioGeneral);
                        System.out.println("Mayor: " + mayor);
                        System.out.println("Menor: " + menor);

                        for (int i = 0; i < numeroGrupos; i++) {

                            System.out.println("\nGrupo " + (i + 1));
                            System.out.println("Trabajadores: " + cantidadGrupos[i]);
                            System.out.println("Suma: " + sumasGrupos[i]);
                            System.out.println("Promedio: " + promediosGrupos[i]);
                            System.out.println("Mayor: " + maximosGrupos[i]);
                            System.out.println("Menor: " + minimosGrupos[i]);

                        }

                    } else {

                        System.out.println("Primero debe procesar trabajadores.");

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
