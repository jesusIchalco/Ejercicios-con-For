import java.util.Random;
public class EjercicioFor24 {
    public static void main(String[] args) {
        Random random = new Random();
        for (int f = 1; f <= 10; f++){
            for (int c = 6; c <= 6; c++){
                int numero = random.nextInt(6)+1;
                System.out.print("Tiro numero "+f+": "+numero);
            }
            System.out.println();
        }
    }
}