import java.util.Scanner;

public class Exercicio7 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String Login,Senha;

        System.out.print("Login ---> ");
        Login = sc.next();

        if (Login.equals("admin")) {
            System.out.print("Senha ---> ");
            Senha = sc.next();

            if (Senha.equals("fiap2026")) {
                System.out.println("Acesso liberado");
            }
            else {
                System.out.println("Senha incorreta");
                    }
                }
            else {
            System.out.println("Usuário não encontrado");
            }
        }
     }
