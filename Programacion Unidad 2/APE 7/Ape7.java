
import java.util.Scanner;
public class Ape7 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        double nota_individual;
        double nota_grupal;
        double nota_final;
        double promedio;
        String desempeno;
        String estado;
        // Ingreso de calificaciones
        System.out.print("Ingrese la nota de evaluacion individual: ");
        nota_individual = entrada.nextDouble();

        System.out.print("Ingrese la nota del trabajo grupal: ");
        nota_grupal = entrada.nextDouble();

        System.out.print("Ingrese la nota de evaluacion final: ");
        nota_final = entrada.nextDouble();

        // Validacion de calificaciones
        if (nota_individual >= 0 && nota_individual <= 10 &&
                nota_grupal >= 0 && nota_grupal <= 10 &&
                nota_final >= 0 && nota_final <= 10) {

            // Calculo del promedio ponderado
            promedio = (nota_individual * 0.30) +
                    (nota_grupal * 0.30) +
                    (nota_final * 0.40);

            // Clasificacion del desempeno
            if (promedio >= 9) {
                desempeno = "Excelente";
            } else if (promedio >= 8) {
                desempeno = "Muy bueno";
            } else if (promedio >= 7) {
                desempeno = "Bueno";
            } else if (promedio >= 5) {
                desempeno = "Regular";
            } else {
                desempeno = "Deficiente";
            }

            // Determinar si aprobo o reprobo
            if (promedio >= 7) {
                estado = "Aprobado";
            } else {
                estado = "Reprobado";
            }

            // Mostrar resultados
            System.out.println("\n----- RESULTADOS -----");
            System.out.println("Nota individual: " + nota_individual);
            System.out.println("Nota grupal: " + nota_grupal);
            System.out.println("Nota evaluacion final: " + nota_final);
            System.out.printf("Promedio ponderado: %.2f%n", promedio);
            System.out.println("Nivel de desempeno: " + desempeno);
            System.out.println("Estado final: " + estado);

            // Mensajes adicionales
            if (promedio < 7) {
                System.out.println("El estudiante requiere refuerzo academico");
            }

            if (promedio >= 9) {
                System.out.println("¡Felicitaciones! Rendimiento sobresaliente");
            }

        } else {
            System.out.println("Error: Las calificaciones deben estar entre 0 y 10.");
        }
        entrada.close();
    }
}
