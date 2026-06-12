public class EjercicioFor13 {
    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5; j++) {
                int resultado = i * j;
                System.out.println(i + " x " + j + " = " + resultado);
            }          
            System.out.println();
        }
    }
}
