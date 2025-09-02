import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class exercicio06 {
    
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
        
        System.out.println("=== EXERCÍCIO F ===");
        
        System.out.println("1. Lista de nomes (com lambda p -> p.getNome()):");
        List<String> nomesLambda = produtos.stream()
                .map(p -> p.getNome())
                .collect(Collectors.toList());
        System.out.println("   " + nomesLambda);
        
        System.out.println("\n2. Lista de nomes (com method reference Produto::getNome):");
        List<String> nomesMethodRef = produtos.stream()
                .map(Produto::getNome)
                .collect(Collectors.toList());
        System.out.println("   " + nomesMethodRef);
        
        System.out.println("\n3. Comparação:");
        System.out.println("   As duas listas são iguais? " + nomesLambda.equals(nomesMethodRef));
        
        System.out.println("\n4. Outros exemplos de method reference:");
        
        List<Double> precos = produtos.stream()
                .map(Produto::getPreco)
                .collect(Collectors.toList());
        System.out.println("   Preços: " + precos);
        
        List<String> categorias = produtos.stream()
                .map(Produto::getCategoria)
                .distinct()
                .collect(Collectors.toList());
        System.out.println("   Categorias únicas: " + categorias);
    }
}