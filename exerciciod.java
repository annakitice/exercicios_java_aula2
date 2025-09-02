import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class exercicio04 {
    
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
        
        System.out.println("=== EXERCÍCIO D ===");
        System.out.println("Método buscarProdutoPorNome criado e testado:");
        
        System.out.println("\n1. Buscando produto 'Notebook':");
        Optional<Produto> resultado1 = buscarProdutoPorNome(produtos, "Notebook");
        System.out.println("   Resultado: " + resultado1);
        
        System.out.println("\n2. Buscando produto '1984':");
        Optional<Produto> resultado2 = buscarProdutoPorNome(produtos, "1984");
        System.out.println("   Resultado: " + resultado2);
        
        System.out.println("\n3. Buscando produto 'Abacaxi' (inexistente):");
        Optional<Produto> resultado3 = buscarProdutoPorNome(produtos, "Abacaxi");
        System.out.println("   Resultado: " + resultado3);
        
        System.out.println("\n4. Verificando se os produtos foram encontrados:");
        System.out.println("   'Notebook' encontrado? " + resultado1.isPresent());
        System.out.println("   '1984' encontrado? " + resultado2.isPresent());
        System.out.println("   'Abacaxi' encontrado? " + resultado3.isPresent());
    }
    
    public static Optional<Produto> buscarProdutoPorNome(List<Produto> produtos, String nome) {
        return produtos.stream()
                .filter(p -> p.getNome().equalsIgnoreCase(nome))
                .findFirst();
    }
}