public class EjercicioFor27 {
    public static void main(String[] args) {
        for (int filas = 1; filas <= 5; filas++) {
            for (int espacio = 1; espacio <= 5 - filas ; espacio++) {
                System.out.print(" ");
            }
            for (int i = 1; i <=filas; i++) {
                System.out.print(i);
            }
            for (int j = filas -1 ; j >= 1; j--) {
                System.out.print(j);
            }
            System.out.println();
        }
    }
}