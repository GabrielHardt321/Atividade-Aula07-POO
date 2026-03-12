package exercicio_3;
import java.util.ArrayList;
import java.util.Random;                                                                                                           

public class Sorteio {
    public static void main(String[] args) {
        ArrayList<String> nomes = new ArrayList<>();    
        nomes.add("Alfredo");
        nomes.add("Beto");
        nomes.add("Juninho");
        nomes.add("Pedrinho");
        nomes.add("Chaves");  

        Random gerador = new Random();
        int indiceSorteado = gerador.nextInt(nomes.size());

        System.out.println("\nO nome sorteado foi: " + nomes.get(indiceSorteado));
    }
}