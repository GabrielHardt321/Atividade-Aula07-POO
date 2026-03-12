package exercicio_2;
import java.util.Scanner;

public class TestePessoa {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite o nome: ");
        String nome = entrada.nextLine();

        System.out.print("Digite sua idade: ");
        int idade = entrada.nextInt();

        Pessoa p = new Pessoa(nome, idade);
        System.out.println("Pessoa criada: " + p.nome + " " + p.idade + " anos");

        entrada.close();
    }
}
