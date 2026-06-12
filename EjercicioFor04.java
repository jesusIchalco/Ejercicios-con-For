import java.util.*;
public class EjercicioFor04 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int pos = 0;
        int nega = 0;
        int cero = 0;
        System.out.println("Por favor, ingrese 15 números:");
        for (int i = 1; i <= 15; i++){
            System.out.print("Número " + i + ": ");
            int nu=s.nextInt();
            if (nu > 0) {
                pos++;
            } else if (nu < 0) {
                nega++;
            } else {
                cero++;
            }
        }
        System.out.println("Resultados:");
        System.out.println("Positivos: " + pos);
        System.out.println("Negativos: " + nega);
        System.out.println("Ceros: " + cero);
    }
}
