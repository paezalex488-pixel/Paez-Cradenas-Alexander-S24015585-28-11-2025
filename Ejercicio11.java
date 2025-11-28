import java.util.Scanner;
public class Ejercicio11{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int[] nums = new int[8];

        for (int i = 0; i < 8; i++){
            System.out.print(" Número " + (i + 1) + ": ");
            nums[i] = sc.nextInt();
        }

        System.out.print(" Número a buscar: ");
        int buscado = sc.nextInt();
        boolean existe = false;

        for (int n : nums){
            if (n == buscado){
                existe = true;
                break;
            }
        }

        if (existe) System.out.println(" El número SÍ está en el arreglo. ");
        else System.out.println(" El número NO está en el arreglo. ");
    }
}
