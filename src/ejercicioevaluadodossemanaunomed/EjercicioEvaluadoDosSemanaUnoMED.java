package ejercicioevaluadodossemanaunomed;

/**
 *
 * @author carlo
 */
import java.util.Scanner;

public class EjercicioEvaluadoDosSemanaUnoMED {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("====================");
        System.out.println("Promedio de Ciclo");
        System.out.println("====================");
        System.out.println("Digite la nota del primer parcial: ");
        double examenUno = sc.nextDouble();
        System.out.println("Digite la nota del segundo parcial: ");
        double examenDos = sc.nextDouble();
        System.out.println("Digite la nota del tercer parcial: ");
        double examenTres = sc.nextDouble();
        System.out.println("Digite la nota de la tarea: ");
        double tarea = sc.nextDouble();
        double promedio = (examenUno * 0.20) + (examenDos * 0.25) + (examenTres * 0.40) + (tarea * 0.15);
        System.out.printf("El promedio del ciclo es: %.2f%n", promedio);
    }
}
