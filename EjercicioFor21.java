public class EjercicioFor21 {
    public static void main(String[] args) {
        for (int f = 1; f <= 5; f++) {
            for (int c = 1; c <= 5; c++) {
                int resultado = f * c;
                System.out.print(resultado + " ");
            }
            System.out.println();
        }
    }
}