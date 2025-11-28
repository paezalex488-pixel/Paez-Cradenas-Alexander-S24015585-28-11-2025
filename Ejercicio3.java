import java.util.Scanner;
public class Ejercicio3{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int opcion;
        double adeudo = 1000.00;
        String continuar;

        do {
            System.out.println("      CAJERO AUTOMÁTICO DE ENERGÍA     ");
            System.out.println("1. Consulta de adeudo");
            System.out.println("2. Pago del mes");
            System.out.println("3. Pago de adeudo");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println(" CONSULTA DE ADEUDO ");
                    System.out.println(" Su adeudo actual es: $" + adeudo);
                    break;

                case 2:
                    System.out.println(" PAGO DEL MES ");
                    System.out.println(" El adeudo actual es: $" + adeudo);
                    System.out.print(" Ingrese el monto a pagar: ");
                    double pagoMes = sc.nextDouble();

                    if (pagoMes <= adeudo) {
                        adeudo -= pagoMes;
                        System.out.println(" Pago realizado con éxito. ");
                        System.out.println(" Adeudo restante: $" + adeudo);
                    } else {
                        System.out.println(" El pago excede el adeudo. ");
                    }
                    break;

                case 3:
                    System.out.println(" PAGO DE ADEUDO TOTAL ");
                    System.out.println(" Su adeudo es: $" + adeudo);
                    System.out.print(" Ingrese el monto a pagar: ");
                    double pagoTotal = sc.nextDouble();

                    if (pagoTotal == adeudo) {
                        adeudo = 0;
                        System.out.println(" Adeudo liquidado. ¡Gracias! ");
                    } else {
                        System.out.println(" Para liquidar debe pagar exactamente: $" + adeudo);
                    }
                    break;

                case 4:
                    System.out.println(" Gracias por utilizar el cajero. ¡Hasta luego! ");
                    return;

                default:
                    System.out.println(" Opción inválida. ");
            }

            System.out.print(" ¿Desea realizar otro servicio? (si/no): ");
            continuar = sc.next();

        } while (continuar.equalsIgnoreCase("si"));

        System.out.println(" Gracias por utilizar el cajero. ¡Hasta luego! ");
    }
}
