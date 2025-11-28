import java.util.Scanner;
public class Ejercicio4{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        double saldo = 5000.00;
        double retiro;
        String continuar;

        do {
            System.out.println("       CAJERO AUTOMÁTICO");
            System.out.println(" Saldo disponible: $" + saldo);
            System.out.print(" Ingrese el monto a retirar: ");
            retiro = sc.nextDouble();

            if (retiro <= saldo) {
                saldo -= retiro;
                System.out.println(" Retiro exitoso. ");
                System.out.println(" Saldo actualizado: $" + saldo);
            } else {
                System.out.println(" Saldo insuficiente.");
            }

            System.out.print(" ¿Desea hacer otro retiro? (si/no): ");
            continuar = sc.next();

        } while (continuar.equalsIgnoreCase("si"));

        System.out.println(" Gracias por usar el cajero. ¡Hasta luego! ");
    }
}
