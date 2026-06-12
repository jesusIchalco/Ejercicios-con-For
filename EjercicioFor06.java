public class EjercicioFor06 {
    public static void main(String[] args) {
        int f = 5;
        for (int i = f; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
