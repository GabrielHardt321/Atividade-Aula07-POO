import java.util.Scanner;

public class Produto{
    private String nome;
    private double preco;

    public Produto(){
    }

    public String getNome() {return nome;}
    public double getPreco() {return preco;}

    public Produto(String nome, double preco){
        this.nome = nome;
        if (preco < 0) {
            this.preco = 0.0;
            System.out.println("Preço Invalido!");
        } else{
            this.preco = preco;
        }
    }

    public class ExercicioProduto {
        public static void main(String[] args) {
            Scanner leitor = new Scanner(System.in);

            System.out.println("Digite o nome produto: ");
            String nomeDigitado = leitor.nextLine();

            System.out.println("Digite o preco: ");
            double precoDigitado = leitor.nextDouble();

            Produto meuProduto = new Produto(nomeDigitado, precoDigitado);

            System.out.println("/n---Cadastro---/n");
            System.out.println("Produto: " + meuProduto.getNome());
            System.out.println("Preco: " + meuProduto.getPreco());

            leitor.close();
        }
    }
}