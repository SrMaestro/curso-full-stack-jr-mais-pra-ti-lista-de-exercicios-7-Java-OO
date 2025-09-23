package Exercicio01;

public class Teste {
    public static void main(String[] args) {
        System.out.println("=== DEMONSTRAÇÃO DA CLASSE PRODUTO ===\n");

        // Teste 1: Criando instâncias válidas
        System.out.println("1. Criando produtos válidos:");
        try {
            Produto produto1 = new Produto("Notebook", 2500.00, 10);
            System.out.println("✓ " + produto1);

            Produto produto2 = new Produto("Mouse", 89.90, 50);
            System.out.println("✓ " + produto2);
        } catch (IllegalArgumentException e) {
            System.out.println("✗ Erro inesperado: " + e.getMessage());
        }

        // Teste 2: Alterando valores válidos
        System.out.println("\n2. Alterando valores válidos:");
        try {
            Produto produto = new Produto("Teclado", 150.00, 20);
            System.out.println("Antes: " + produto);

            produto.setPreco(129.90);
            produto.setQuantidadeEmEstoque(15);
            produto.setNome("Teclado Mecânico");

            System.out.println("Depois: " + produto);
        } catch (IllegalArgumentException e) {
            System.out.println("✗ Erro inesperado: " + e.getMessage());
        }

        // Teste 3: Tentativas de atribuições inválidas
        System.out.println("\n3. Testando validações - atribuições inválidas:");

        // Teste 3.1: Nome nulo
        System.out.println("\n3.1 Tentando definir nome nulo:");
        try {
            Produto produto = new Produto("Exercicio01.Produto Válido", 100.00, 5);
            produto.setNome(null);
            System.out.println("✗ Não deveria chegar aqui!");
        } catch (IllegalArgumentException e) {
            System.out.println("✓ Capturado: " + e.getMessage());
        }

        // Teste 3.2: Nome vazio
        System.out.println("\n3.2 Tentando definir nome vazio:");
        try {
            Produto produto = new Produto("Exercicio01.Produto Válido", 100.00, 5);
            produto.setNome("   ");
            System.out.println("✗ Não deveria chegar aqui!");
        } catch (IllegalArgumentException e) {
            System.out.println("✓ Capturado: " + e.getMessage());
        }

        // Teste 3.3: Preço negativo
        System.out.println("\n3.3 Tentando definir preço negativo:");
        try {
            Produto produto = new Produto("Exercicio01.Produto Válido", 100.00, 5);
            produto.setPreco(-50.00);
            System.out.println("✗ Não deveria chegar aqui!");
        } catch (IllegalArgumentException e) {
            System.out.println("✓ Capturado: " + e.getMessage());
        }

        // Teste 3.4: Quantidade em estoque negativa
        System.out.println("\n3.4 Tentando definir quantidade negativa:");
        try {
            Produto produto = new Produto("Exercicio01.Produto Válido", 100.00, 5);
            produto.setQuantidadeEmEstoque(-10);
            System.out.println("✗ Não deveria chegar aqui!");
        } catch (IllegalArgumentException e) {
            System.out.println("✓ Capturado: " + e.getMessage());
        }

        // Teste 3.5: Construtor com valores inválidos
        System.out.println("\n3.5 Tentando criar produto com valores inválidos no construtor:");
        try {
            Produto produto = new Produto("", -10.00, -5);
            System.out.println("✗ Não deveria chegar aqui!");
        } catch (IllegalArgumentException e) {
            System.out.println("✓ Capturado: " + e.getMessage());
        }

        // Teste 4: Demonstração de que os valores permanecem consistentes
        System.out.println("\n4. Demonstração de consistência dos dados:");
        try {
            Produto produto = new Produto("Monitor", 800.00, 8);
            System.out.println("Estado inicial: " + produto);

            // Tentativa de alteração inválida
            try {
                produto.setPreco(-100.00);
            } catch (IllegalArgumentException e) {
                System.out.println("Tentativa de preço negativo bloqueada: " + e.getMessage());
            }

            // O valor deve permanecer o mesmo
            System.out.println("Estado após tentativa inválida: " + produto);

        } catch (IllegalArgumentException e) {
            System.out.println("✗ Erro inesperado: " + e.getMessage());
        }

        System.out.println("\n=== FIM DA DEMONSTRAÇÃO ===");
    }
}
