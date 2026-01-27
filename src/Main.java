import java.util.Scanner;

public class Main {
    public static void main (String[] ar) {

        Scanner sc = new Scanner(System.in);

        int numero, resultado;

        numero = sc.nextInt();

        for (int i = 0; i<= numero; i++){

            resultado = numero * i;
            System.out.println(numero + " x " + i + " = " + resultado);
        }



        sc.close();
}
}