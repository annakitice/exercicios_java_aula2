import java.util.Arrays;
import java.util.List;

public class exercicio03 {
    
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
        
        System.out.println("=== EXERCÍCIO C ===");
        
        System.out.println("Produtos da categoria 'Livros':");
        produtos.stream()
                .filter(p -> "Livros".equals(p.getCategoria()))
                .forEach(p -> System.out.println("   - " + p.getNome() + ": R$" + p.getPreco()));
        
        double totalLivros = produtos.stream()
                .filter(p -> "Livros".equals(p.getCategoria()))
                .mapToDouble(Produto::getPreco)
                .sum();
        
        long quantidadeLivros = produtos.stream()
                .filter(p -> "Livros".equals(p.getCategoria()))
                .count();
        
        System.out.println("\nResumo:");
        System.out.println("Quantidade de livros: " + quantidadeLivros);
        System.out.println("Valor total do estoque de livros: R$" + totalLivros);
        System.out.println("Preço médio dos livros: R$" + (totalLivros / quantidadeLivros));
    }
}