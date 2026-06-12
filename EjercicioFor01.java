public class EjercicioFor01 {
    public static void main(String[] args) {
        int suma = 0; 
        for (int i = 2 ; i <= 30; i+=2) {
            System.out.println("Dia: " + i);
            suma += i; 
        }
        System.out.println("La suma de los numeros pares es: " + suma);
    }
}
