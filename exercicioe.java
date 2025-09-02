import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class exercicio05 {
    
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
        
        System.out.println("=== EXERCÍCIO E ===");
        System.out.println("Chamando buscarProdutoPorNome do exercicio04");
        
        System.out.println("\n1. Buscando produto 'Notebook' (que existe):");
        Optional<Produto> produtoExistente = exercicio04.buscarProdutoPorNome(produtos, "Notebook");
        produtoExistente.ifPresent(produto -> {
            System.out.println("   Produto encontrado!");
            System.out.println("   Nome: " + produto.getNome());
            System.out.println("   Preço: R$" + produto.getPreco());
            System.out.println("   Categoria: " + produto.getCategoria());
        });
        
        System.out.println("\n2. Buscando produto 'Abacaxi' (que não existe):");
        try {
            Optional<Produto> produtoInexistente = exercicio04.buscarProdutoPorNome(produtos, "Abacaxi");
            Produto produto = produtoInexistente.orElseThrow(() -> 
                new RuntimeException("Produto não encontrado!")
            );
            System.out.println("   " + produto);
        } catch (RuntimeException e) {
            System.out.println("   Erro: " + e.getMessage());
        }
        
        System.out.println("\n3. Buscando produto '1984' (que existe):");
        Optional<Produto> outroProdutoExistente = exercicio04.buscarProdutoPorNome(produtos, "1984");
        outroProdutoExistente.ifPresent(produto -> {
            System.out.println("   Produto encontrado!");
            System.out.println("   Nome: " + produto.getNome());
            System.out.println("   Preço: R$" + produto.getPreco());
            System.out.println("   Categoria: " + produto.getCategoria());
        });
        
        System.out.println("\n4. Buscando produto 'Video Game' (que não existe):");
        try {
            Optional<Produto> outroProdutoInexistente = exercicio04.buscarProdutoPorNome(produtos, "Video Game");
            Produto produto = outroProdutoInexistente.orElseThrow(() -> 
                new RuntimeException("Produto não encontrado!")
            );
            System.out.println("   " + produto);
        } catch (RuntimeException e) {
            System.out.println("   Erro: " + e.getMessage());
        }
    }
}