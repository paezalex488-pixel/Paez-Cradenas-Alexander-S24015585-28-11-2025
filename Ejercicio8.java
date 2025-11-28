public class Ejercicio8{
    public static void main(String args[]){
    
        double depositoMensual = 500;
        double interes = 0.09; // 9%
        double ahorroAcumulado = 0;

        System.out.println(" Cálculo de ahorro mensual con 9% de interés ");

        for (int mes = 1; mes <= 12; mes++){
            ahorroAcumulado += depositoMensual;
            ahorroAcumulado += ahorroAcumulado * interes;
            System.out.println(" Mes " + mes + ": $" + String.format("%.2f", ahorroAcumulado));
        }

        System.out.println(" Total ahorrado al final del año: $" + String.format("%.2f", ahorroAcumulado));
    }
}