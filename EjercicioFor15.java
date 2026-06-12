public class EjercicioFor15 {
    public static void main(String[] args) {
        int f = 5;
        for (int i = 1; i <= f; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j+" ");
            }
            System.out.println();
        }
    }
}