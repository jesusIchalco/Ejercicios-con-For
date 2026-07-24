public class EjercicioFor19 {
    public static void main(String[] args) {
        for (int filas = 0; filas <= 5; filas++) {
            for (int espacio = 0; espacio < filas ; espacio++) {
                System.out.print("  ");
            }
            for (int columnas = 0; columnas <(2* (5 - filas)-1); columnas++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}