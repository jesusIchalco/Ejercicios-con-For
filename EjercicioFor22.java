import java.util.Random;
public class EjercicioFor22 {
    public static void main(String[] args) {
        Random random = new Random();
        for (int f = 1; f <= 10; f++){
            int numero = random.nextInt(100);
            System.out.println(numero);
        }
    }
}