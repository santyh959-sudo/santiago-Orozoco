import java.util.Scanner;

public class principal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        metodos m = new metodos();

        System.out.println("Ingrese dimencion de la matriz");
        int n = sc.nextInt();

        obj7[][] mat = new obj7[n][6];

        m.llenarMat(mat);
        m.ordenar(mat);
        m.mostrarMat(mat);
    }
}
