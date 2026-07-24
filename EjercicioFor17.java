public class EjercicioFor17 {
    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5; j++) {
                // Condición: Primera fila, última fila, primera columna o última columna
                if (i == 1 || i == 5 || j == 1 || j == 5) {
                    System.out.print("* ");
                } else {
                    System.out.print("  "); // Dos espacios en blanco para mantener el hueco
                }
            }
            System.out.println();
        }
    }
}
