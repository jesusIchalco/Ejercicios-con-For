import java.util.Random;
public class EjercicioFor26 {
    public static void main(String[] args) {
        Random random = new Random();
        for (int i = 1; i <= 10; i++) {
            int numero = random.nextInt(10)+1;
            System.out.print(numero+" ");
            for (int j = 1; j <=numero; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}