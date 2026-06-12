import java.util.*;
public class EjercicioFor08 {
    public static void main(String[] args) {
        Scanner s= new Scanner(System.in);
        System.out.println("FACTORIALES");
        System.out.print("Ingrese un número: ");
        int numero = s.nextInt();
        long factorial = 1;
        for (int i = 1; i <= numero; i++) {
            factorial = factorial * i;
        }
        System.out.println(numero + "! = " + factorial);
    }
}
