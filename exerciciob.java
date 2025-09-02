import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class exercicio02 {
    
    public static void main(String[] args) {
     
        List<Produto> produtos = Arrays.asList(
            new Produto("Notebook", 2500.0, "Eletrônicos"),
            new Produto("Smartphone", 1200.0, "Eletrônicos"),
            new Produto("Tablet", 800.0, "Eletrônicos"),
            new Produto("Dom Casmurro", 35.0, "Livros"),
            new Produto("O Cortiço", 42.0, "Livros"),
            new Produto("1984", 55.0, "Livros"),
            new Produto("Fones de Ouvido", 150.0, "Eletrônicos"),
            new Produto("Memórias Póstumas", 38.0, "Livros")
        );
        
        System.out.println("=== EXERCÍCIO B ===");
        
        List<Double> precosAltos = produtos.stream()
                .filter(p -> p.getPreco() > 500.0)
                .map(p -> p.getPreco())
                .collect(Collectors.toList());
        
        System.out.println("Produtos com preço acima de R$500:");
        produtos.stream()
                .filter(p -> p.getPreco() > 500.0)
                .forEach(p -> System.out.println("   - " + p.getNome() + ": R$" + p.getPreco()));
        
        System.out.println("\nLista de preços acima de R$500: " + precosAltos);
        System.out.println("Quantidade de produtos caros: " + precosAltos.size());
    }
}