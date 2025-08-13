import java.util.Scanner;

public class Aula1 {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite seu nome: ");
        String nome = scanner.nextLine();   
        System.out.println("Hello, " + nome);
        scanner.close();
    }
}
