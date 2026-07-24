import java.util.Random;
public class EjercicioFor23 {
    public static void main(String[] args) {
        int par =0;
        int impar=0;
        Random random = new Random();
        for (int f = 1; f <= 20; f++){
            int numero = random.nextInt(50);
            if (numero % 2 == 0) {
                System.out.println(numero);
                par++;
            }else{
                System.out.println(numero);
                impar++;
            }
        }
        System.out.println("Cantidad de números PARES: " + par);
        System.out.println("Cantidad de números IMPARES: " + impar);
    }
}