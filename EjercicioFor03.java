import java.util.*;
public class EjercicioFor03 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int nma=0;
        for (int i = 1; i <= 10; i++){
            System.out.print("Ingrese número: ");
          int nu=s.nextInt();
            if (nu > nma) {
                nma = nu;
            }
        }
        System.out.println("El Numero Mayor Es: " + nma);
    }
}
