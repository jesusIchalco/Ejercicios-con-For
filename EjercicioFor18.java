public class EjercicioFor18 {
    public static void main(String[] args) {
        for (int filas = 1; filas <= 5; filas++) {
            for (int espacio = 1; espacio <= 5 - filas ; espacio++) {
                System.out.print(" ");
            }
            for (int columnas = 1; columnas <=(2* filas - 1); columnas++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}