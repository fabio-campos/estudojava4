import java.util.Scanner;

public class Main {
    public static void main(String []ãr){

        Scanner sc = new Scanner(System.in);

        String senhaCorreta = "admin@123";
        String senha;

        System.out.print("Insira sua senha: ");
        senha = sc.nextLine();

       while (!senha.equals(senhaCorreta)){
           System.out.println("Senha incorreta, tente novamente: ");
           senha = sc.nextLine();
       }

       System.out.println("Você está logado, seja bem vindo!");

    }




}


