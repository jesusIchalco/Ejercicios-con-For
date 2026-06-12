import java.util.*;
public class EjercicioFor11 {
    public static void main(String[] args) {
        Scanner s= new Scanner(System.in);
        double sumaNotas = 0;
        int notaAlta = Integer.MIN_VALUE;
        int notaBaja = Integer.MAX_VALUE;
        int aprobados = 0;
        int desaprobados = 0;
        System.out.println("Por favor, ingrese las notas de los 30 estudiantes:");
        for (int i = 1; i <= 30; i++) {
            System.out.print("Estudiante " + i + ": ");
            int nota = s.nextInt();
            sumaNotas += nota;
            if (nota > notaAlta) {
                notaAlta = nota;
            }
            if (nota < notaBaja) {
                notaBaja = nota;
            }
            if (nota >= 11.0) {
                aprobados++;
            } else {
                desaprobados++;
            }
        }
        double promedioGeneral = sumaNotas / 30;
        System.out.println("\n--- Reporte Final de Notas ---");
        System.out.println("Promedio general: " + promedioGeneral);
        System.out.println("Nota más alta: " + notaAlta);
        System.out.println("Nota más baja: " + notaBaja);
        System.out.println("Cantidad de aprobados: " + aprobados);
        System.out.println("Cantidad de desaprobados: " + desaprobados);
    }
}