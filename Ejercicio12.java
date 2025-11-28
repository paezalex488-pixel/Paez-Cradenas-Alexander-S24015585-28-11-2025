import java.util.Scanner;
public class Ejercicio12{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        double[] ventas = new double[7];
        double total = 0;
        int diaMayor = 0;

        for (int i = 0; i < 7; i++){
            System.out.print(" Venta día" + (i + 1) + ": ");
            ventas[i] = sc.nextDouble();
            total += ventas[i];
            if (ventas[i] > ventas[diaMayor]) diaMayor = i;
        }

        System.out.println(" Total semanal: $" + total);
        System.out.println(" Día con mayor venta: Día " + (diaMayor + 1));
    }
}
