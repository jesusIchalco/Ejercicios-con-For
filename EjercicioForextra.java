import java.util.*;
public class EjercicioForextra {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("CALCULADORA DEL: ");
        int m=s.nextInt();
        for (int i = 1 ; i <= 10; i++) {
            System.out.println(m + " x " + i + " = " + (m * i));
        }
    }
}
