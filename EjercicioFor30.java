public class EjercicioFor30 {
    public static void main(String[] args) {
        int filas = 4;
        int columnas = 5;

        for (int i = 0; i < filas; i++) {
            // Filas pares (0, 2): de izquierda a derecha
            if (i % 2 == 0) {
                int inicioFila = (i * columnas) + 1;
                for (int j = 0; j < columnas; j++) {
                    System.out.print((inicioFila + j) + " ");
                }
            } 
            // Filas impares (1, 3): de derecha a izquierda (reversa)
            else {
                int finFila = (i + 1) * columnas;
                for (int j = 0; j < columnas; j++) {
                    System.out.print((finFila - j) + " ");
                }
            }
            System.out.println();
        }
    }
}
