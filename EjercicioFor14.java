public class EjercicioFor14 {
    public static void main(String[] args) {
        int f = 5;
        int contador = 1;
        for (int i = 1; i <= f; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(contador + " ");
                contador++;
            }
            System.out.println();
        }
    }
}