import java.util.Arrays;
import java.util.List;

public class exercicio01 {
    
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
        
        System.out.println("=== EXERCÍCIO A ===");
        
        System.out.println("1. Método tradicional (forEach + if):");
        produtos.forEach(produto -> {
            if ("Eletrônicos".equals(produto.getCategoria())) {
                System.out.println("   - " + produto.getNome());
            }
        });
        
        System.out.println("\n2. Método funcional (stream + filter):");
        produtos.stream()
                .filter(p -> "Eletrônicos".equals(p.getCategoria()))
                .forEach(p -> System.out.println("   - " + p.getNome()));
    }
}