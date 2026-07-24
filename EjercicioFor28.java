public class EjercicioFor28 {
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
        for (int filas = 4; filas >= 1; filas--) {
            for (int espacio = 0; espacio <= 4 - filas ; espacio++) {
                System.out.print(" ");
            }
            for (int columnas = 1; columnas <=(2* filas - 1); columnas++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
