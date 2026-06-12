public class EjercicioFor10 {
    public static void main(String[] args) {
        int ahorroTotal = 0;
        System.out.println("Registro de ahorro mensual:");
        for (int mes = 1; mes <= 12; mes++) {
            int ahorroMes = mes * 10; 
            System.out.println("Mes " + mes + " - Ahorro sugerido: S/" + ahorroMes);
            ahorroTotal += ahorroMes;
        }
        System.out.println("Resultado final:");
        System.out.println("Dinero total ahorrado al finalizar el año: S/" + ahorroTotal);
    }
}
