import java.util.Scanner;
public class Ejercicio16{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        String[][] ropa = new String[3][3];
        String[] titulos = {"Artículo", "Talla", "Color"};

        for (int i = 0; i < 3; i++){
            System.out.println(" Registro del artículo " + (i + 1));

            for (int j = 0; j < 3; j++){
                System.out.print(titulos[j] + ": ");
                ropa[i][j] = sc.next();
            }
        }

        System.out.println(" Tabla de artículos: ");
        System.out.println("Artículo\tTalla\tColor");
        for (String[] fila : ropa){
            System.out.println(fila[0] + "\t\t" + fila[1] + "\t" + fila[2]);
        }
    }
}
