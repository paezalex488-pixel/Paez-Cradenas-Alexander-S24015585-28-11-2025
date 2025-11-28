import java.util.Scanner;
public class Ejercicio17{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        String[][] atletas = new String[5][4];
        double mejorTiempo = Double.MAX_VALUE;
        int mejor = 0;

        for (int i = 0; i < 5; i++){
            System.out.print(" Nombre: ");
            atletas[i][0] = sc.next();
            System.out.print(" Apellido: ");
            atletas[i][1] = sc.next();
            System.out.print(" Especialidad: ");
            atletas[i][2] = sc.next();
            System.out.print(" Tiempo (s): ");
            atletas[i][3] = sc.next();

            double tiempo = Double.parseDouble(atletas[i][3]);

            if (tiempo < mejorTiempo){
                mejorTiempo = tiempo;
                mejor = i;
            }
        }

        System.out.println(" Datos capturados: ");
        System.out.println(" Nombre\tApellido\tEspecialidad\tTiempo ");
        for (String[] fila : atletas){
            System.out.println(fila[0] + "\t" + fila[1] + "\t\t" + fila[2] + "\t\t" + fila[3]);
        }

        System.out.println(" Mejor tiempo: " + atletas[mejor][0] + " " + atletas[mejor][1] + " con " + mejorTiempo + " segundos.");
    }
}
