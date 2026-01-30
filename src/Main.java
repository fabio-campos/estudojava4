import java.util.Scanner;

public class Main {
    public static void main(String[]ar){

    String email;

    Scanner sc = new Scanner(System.in);

    System.out.println("Insira seu e-mail: ");
    email = sc.nextLine();

        while (!email.endsWith(".com") || !email.contains("@")){
        System.out.println("E-mail invalido, por favor digite novamente");
        email = sc.nextLine();
        }

        sc.close();

        System.out.println("E-mail cadastrado com sucesso!");



    }
}