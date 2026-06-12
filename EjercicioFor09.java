import java.util.*;
public class EjercicioFor09 {
    public static void main(String[] args) {
        Scanner s= new Scanner(System.in);
        int sumaEdades = 0;
        int edadMayor = Integer.MIN_VALUE; // Inicia con el valor más bajo
        int edadMenor = Integer.MAX_VALUE; // Inicia con el valor más alto
        int mayoresDeEdad = 0;
        int menoresDeEdad = 0;
        System.out.println("Ingrese las edades:");
        for (int i = 1; i <= 15; i++) {
            System.out.print("Persona " + i + ": ");
            int edad = s.nextInt();
            // Acumula para el promedio
            sumaEdades += edad;
            // Determina edad mayor y menor
            if (edad > edadMayor) {
                edadMayor = edad;
            }
            if (edad < edadMenor) {
                edadMenor = edad;
            }
            // Contar mayores y menores de edad (asumiendo 18 años como mayoría de edad)
            if (edad >= 18) {
                mayoresDeEdad++;
            } else {
                menoresDeEdad++;
            }
        }
        double promedio = (double) sumaEdades / 15;
        System.out.println("Resultados de la encuesta:");
        System.out.println("Promedio de edades: " + promedio);
        System.out.println("Edad mayor: " + edadMayor);
        System.out.println("Edad menor: " + edadMenor);
        System.out.println("Cantidad de mayores de edad: " + mayoresDeEdad);
        System.out.println("Cantidad de menores de edad: " + menoresDeEdad);
    }
}
