public class EjercicioFor16 {
    public static void main(String[] args) {
        int n = 5;

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                
                // Condición: Primera fila, última fila, primera columna o última columna
                if (i == 1 || i == n || j == 1 || j == n) {
                    System.out.print("* ");
                } else {
                    System.out.print("  "); // Dos espacios en blanco para mantener el hueco
                }
            }
            System.out.println(); // Salto de línea al terminar la fila
        }
    }
}
