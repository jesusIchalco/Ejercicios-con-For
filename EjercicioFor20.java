public class EjercicioFor20 {
    public static void main(String[] args) {
        int filas = 4;
        int columnas = 8;

        // Bucle externo para las filas
        for (int i = 0; i < filas; i++) {
            // Usamos StringBuilder para ir armando la línea eficientemente
            StringBuilder linea = new StringBuilder();
            
            // Bucle interno para las columnas
            for (int j = 0; j < columnas; j++) {
                // Evaluamos si la suma de la fila y la columna es par
                if ((i + j) % 2 == 0) {
                    linea.append("#");
                } else {
                    linea.append(" ");
                }
            }
            // Imprimimos la fila completa y pasamos a la siguiente
            System.out.println(linea.toString());
        }
    }
}
