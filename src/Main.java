import Exercicio01.Produto;
import Exercicio04.*;
import Exercicio05.*;
import Exercicios03.Desenvolvedor;
import Exercicios03.Funcionario;
import Exercicios03.Gerente;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Main {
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


        System.out.println("=== DEMONSTRAÇÃO DO MÉTODO aplicarDesconto ===\n");

        // Criando um produto de exemplo
        Produto notebook = new Produto("Notebook Dell", 2500.00, 10);
        System.out.println("Exercicio01.Produto criado:");
        System.out.println(notebook);

        // Teste 1: Aplicando desconto válido
        System.out.println("\n--- Teste 1: Desconto válido de 20% ---");
        try {
            System.out.println("Preço antes do desconto: R$ " + notebook.getPreco());
            notebook.aplicarDesconto(20.0);
            System.out.println("Preço após 20% de desconto: R$ " + notebook.getPreco());
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }

        // Teste 2: Aplicando desconto de 0% (caso limite)
        System.out.println("\n--- Teste 2: Desconto válido de 0% ---");
        try {
            Produto mouse = new Produto("Mouse Logitech", 150.00, 25);
            System.out.println("Preço antes do desconto: R$ " + mouse.getPreco());
            mouse.aplicarDesconto(0.0);
            System.out.println("Preço após 0% de desconto: R$ " + mouse.getPreco());
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }

        // Teste 3: Aplicando desconto de 50% (caso limite)
        System.out.println("\n--- Teste 3: Desconto válido de 50% ---");
        try {
            Produto teclado = new Produto("Teclado Mecânico", 300.00, 15);
            System.out.println("Preço antes do desconto: R$ " + teclado.getPreco());
            teclado.aplicarDesconto(50.0);
            System.out.println("Preço após 50% de desconto: R$ " + teclado.getPreco());
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }

        // Teste 4: Tentando aplicar desconto negativo (deve lançar exceção)
        System.out.println("\n--- Teste 4: Desconto inválido (-10%) ---");
        try {
            Produto monitor = new Produto("Monitor 24\"", 800.00, 8);
            System.out.println("Preço antes da tentativa de desconto: R$ " + monitor.getPreco());
            monitor.aplicarDesconto(-10.0);
            System.out.println("Preço após desconto: R$ " + monitor.getPreco());
        } catch (Exception e) {
            System.out.println("❌ Erro capturado: " + e.getMessage());
        }

        // Teste 5: Tentando aplicar desconto acima de 50% (deve lançar exceção)
        System.out.println("\n--- Teste 5: Desconto inválido (60%) ---");
        try {
            Produto impressora = new Produto("Impressora Laser", 1200.00, 5);
            System.out.println("Preço antes da tentativa de desconto: R$ " + impressora.getPreco());
            impressora.aplicarDesconto(60.0);
            System.out.println("Preço após desconto: R$ " + impressora.getPreco());
        } catch (Exception e) {
            System.out.println("❌ Erro capturado: " + e.getMessage());
        }

        // Teste 6: Verificando que o produto original não foi afetado pelas exceções
        System.out.println("\n--- Teste 6: Verificação de estado do produto ---");
        System.out.println("Estado final do notebook (após desconto válido de 20%):");
        System.out.println(notebook);

        System.out.println("\n=== Fim da demonstração ===");

        System.out.println("=== SISTEMA DE CÁLCULO DE BÔNUS ===\n");

        // Criando uma lista de funcionários
        List<Funcionario> funcionarios = new ArrayList<>();

        // Adicionando diferentes tipos de funcionários
        try {
            funcionarios.add(new Gerente("Carlos Silva", new BigDecimal("15000.00")));
            funcionarios.add(new Desenvolvedor("Ana Souza", new BigDecimal("8000.00")));
            funcionarios.add(new Gerente("Mariana Oliveira", new BigDecimal("12000.50")));
            funcionarios.add(new Desenvolvedor("Pedro Santos", new BigDecimal("5500.75")));
            funcionarios.add(new Desenvolvedor("Juliana Costa", new BigDecimal("9500.00")));

        } catch (IllegalArgumentException e) {
            System.out.println("Erro ao criar funcionário: " + e.getMessage());
            return;
        }

        // Exibindo os bônus de cada funcionário
        System.out.println("=== BÔNUS DOS FUNCIONÁRIOS ===\n");

        for (Funcionario func : funcionarios) {
            BigDecimal bonus = func.calcularBonus();
            System.out.printf("%s - %s | Bônus: R$ %s%n",
                    func.getClass().getSimpleName(),
                    func.getNome(),
                    bonus);
        }

        // Exibição mais detalhada
        System.out.println("\n=== DETALHES COMPLETOS ===\n");

        for (Funcionario func : funcionarios) {
            System.out.println(func.toString());
        }

        // Estatísticas
        System.out.println("\n=== ESTATÍSTICAS ===\n");

        BigDecimal totalBonus = BigDecimal.ZERO;
        BigDecimal totalSalarios = BigDecimal.ZERO;

        for (Funcionario func : funcionarios) {
            totalBonus = totalBonus.add(func.calcularBonus());
            totalSalarios = totalSalarios.add(func.getSalario());
        }

        System.out.printf("Total de funcionários: %d%n", funcionarios.size());
        System.out.printf("Total em salários: R$ %.2f%n", totalSalarios);
        System.out.printf("Total em bônus: R$ %.2f%n", totalBonus);

        // Teste de validação (deve lançar exceção)
        System.out.println("\n=== TESTE DE VALIDAÇÃO ===\n");

        try {
            Funcionario invalido = new Desenvolvedor("", new BigDecimal("-1000.00"));
        } catch (IllegalArgumentException e) {
            System.out.println("❌ Erro capturado: " + e.getMessage());
        }

        try {
            Funcionario salarioZero = new Gerente("João", BigDecimal.ZERO);
        } catch (IllegalArgumentException e) {
            System.out.println("❌ Erro capturado: " + e.getMessage());
        }




        System.out.println("=== DEMONSTRAÇÃO DE POLIMORFISMO EM MEIOS DE TRANSPORTE ===\n");

        // Criando lista de Exercicio04.IMeioTransporte (polimorfismo)
        List<IMeioTransporte> transportes = new ArrayList<>();

        transportes.add(new Carro("Fusca"));
        transportes.add(new Carro("Ferrari"));
        transportes.add(new Bicicleta("Mountain Bike"));
        transportes.add(new Bicicleta("Speed"));
        transportes.add(new Trem("Linha 1 - Azul"));
        transportes.add(new Trem("Expresso"));

        // Demonstração 1: Operações válidas
        System.out.println("=== OPERAÇÕES VÁLIDAS ===\n");

        for (IMeioTransporte transporte : transportes) {
            System.out.println("\n--- " + transporte.getTipo() + " ---");

            try {
                // Operações básicas
                transporte.acelerar(10);
                transporte.acelerar(15);
                transporte.frear(5);
                System.out.println("Velocidade atual: " + transporte.getVelocidadeAtual() + " km/h");

            } catch (OperacaoTransporteException e) {
                System.out.println("❌ Erro: " + e.getMessage());
            }
        }

        // Demonstração 2: Operações específicas para cada tipo
        System.out.println("\n=== OPERAÇÕES ESPECÍFICAS ===\n");

        // Testando limites do Exercicio04.Carro
        System.out.println("--- Testando limites do Exercicio04.Carro ---");
        IMeioTransporte carroEsportivo = new Carro("Porsche");

        try {
            carroEsportivo.acelerar(100);
            carroEsportivo.acelerar(80); // 180 km/h
            carroEsportivo.acelerar(30); // Tentativa de 210 km/h - DEVE FALHAR
        } catch (OperacaoTransporteException e) {
            System.out.println("❌ Erro esperado: " + e.getMessage());
        }

        // Testando limites da Exercicio04.Bicicleta
        System.out.println("\n--- Testando limites da Exercicio04.Bicicleta ---");
        IMeioTransporte bike = new Bicicleta("Profissional");

        try {
            bike.acelerar(25);
            bike.acelerar(20); // Tentativa de 45 km/h - DEVE FALHAR
        } catch (OperacaoTransporteException e) {
            System.out.println("❌ Erro esperado: " + e.getMessage());
        }

        // Testando limites do Exercicio04.Trem
        System.out.println("\n--- Testando limites do Exercicio04.Trem ---");
        IMeioTransporte trem = new Trem("Metrô");

        try {
            trem.acelerar(15);
            trem.acelerar(25); // Tentativa de aceleração rápida - DEVE FALHAR
        } catch (OperacaoTransporteException e) {
            System.out.println("❌ Erro esperado: " + e.getMessage());
        }

        // Demonstração 3: Operações inválidas (valores negativos)
        System.out.println("\n=== OPERAÇÕES INVÁLIDAS (VALORES NEGATIVOS) ===\n");

        IMeioTransporte teste = new Carro("Teste");

        try {
            teste.acelerar(-10); // DEVE FALHAR
        } catch (OperacaoTransporteException e) {
            System.out.println("❌ Erro esperado: " + e.getMessage());
        }

        try {
            teste.frear(-5); // DEVE FALHAR
        } catch (OperacaoTransporteException e) {
            System.out.println("❌ Erro esperado: " + e.getMessage());
        }

        // Demonstração 4: Frenagem excessiva
        System.out.println("\n=== FRENAGEM EXCESSIVA ===\n");

        IMeioTransporte veiculo = new Bicicleta("Comum");
        veiculo.acelerar(10);

        try {
            veiculo.frear(15); // Tentativa de frear abaixo de zero - DEVE FALHAR
        } catch (OperacaoTransporteException e) {
            System.out.println("❌ Erro esperado: " + e.getMessage());
        }

        // Status final de todos os transportes
        System.out.println("\n=== STATUS FINAL DOS TRANSPORTES ===\n");

        for (IMeioTransporte transporte : transportes) {
            System.out.println(transporte);
        }

        System.out.println("\n=== FIM DA DEMONSTRAÇÃO ===");


        System.out.println("=== SISTEMA DE PAGAMENTOS - DEMONSTRAÇÃO DE POLIMORFISMO ===\n");

        // Criando lista de formas de pagamento (polimorfismo)
        List<FormaPagamento> formasPagamento = new ArrayList<>();

        try {
            formasPagamento.add(new CartaoCredito("1234567812345678", "João Silva", "12/25", "123"));
            formasPagamento.add(new Boleto("00193373700000010000500940144816060680935031",
                    LocalDate.now().plusDays(5)));
            formasPagamento.add(new Pix("joao.silva@email.com", "email"));
            formasPagamento.add(new Pix("12345678901", "cpf"));
            formasPagamento.add(new Pix("+5511999999999", "telefone"));

        } catch (Exception e) {
            System.out.println("Erro ao criar formas de pagamento: " + e.getMessage());
        }

        // Demonstração 1: Pagamentos válidos
        System.out.println("=== PAGAMENTOS VÁLIDOS ===\n");

        BigDecimal[] valores = {
                new BigDecimal("150.50"),
                new BigDecimal("299.99"),
                new BigDecimal("750.00"),
                new BigDecimal("50.00"),
                new BigDecimal("1200.00")
        };

        for (int i = 0; i < formasPagamento.size() && i < valores.length; i++) {
            FormaPagamento forma = formasPagamento.get(i);
            BigDecimal valor = valores[i];

            System.out.println("Tentativa " + (i + 1) + ": " + forma.getDescricao());

            try {
                forma.realizarPagamento(valor);
            } catch (PagamentoInvalidoException e) {
                System.out.println("❌ Erro no pagamento: " + e.getMessage());
            }
            System.out.println("─".repeat(50));
        }

        // Demonstração 2: Pagamentos inválidos (tratamento de exceções)
        System.out.println("\n=== TESTES DE VALIDAÇÃO E EXCEÇÕES ===\n");

        // Teste 1: Cartão com número inválido
        System.out.println("1. Teste - Cartão com número inválido:");
        try {
            FormaPagamento cartaoInvalido = new CartaoCredito("1234", "Maria", "12/25", "123");
            cartaoInvalido.realizarPagamento(new BigDecimal("100.00"));
        } catch (PagamentoInvalidoException e) {
            System.out.println("❌ Erro esperado: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("❌ Erro inesperado: " + e.getMessage());
        }

        // Teste 2: Exercicio05.Boleto vencido
        System.out.println("\n2. Teste - Exercicio05.Boleto vencido:");
        try {
            FormaPagamento boletoVencido = new Boleto("00193373700000010000500940144816060680935031",
                    LocalDate.now().minusDays(1));
            boletoVencido.realizarPagamento(new BigDecimal("200.00"));
        } catch (PagamentoInvalidoException e) {
            System.out.println("❌ Erro esperado: " + e.getMessage());
        }

        // Teste 3: PIX com email inválido
        System.out.println("\n3. Teste - PIX com email inválido:");
        try {
            FormaPagamento pixInvalido = new Pix("email-invalido", "email");
            pixInvalido.realizarPagamento(new BigDecimal("50.00"));
        } catch (PagamentoInvalidoException e) {
            System.out.println("❌ Erro esperado: " + e.getMessage());
        }

        // Teste 4: Valor negativo
        System.out.println("\n4. Teste - Valor de pagamento negativo:");
        try {
            FormaPagamento formaValida = new Pix("chavevalida123", "aleatoria");
            formaValida.realizarPagamento(new BigDecimal("-10.00"));
        } catch (PagamentoInvalidoException e) {
            System.out.println("❌ Erro esperado: " + e.getMessage());
        }

        // Teste 5: Limite excedido
        System.out.println("\n5. Teste - Limite do cartão excedido:");
        try {
            FormaPagamento cartao = new CartaoCredito("1234567812345678", "João", "12/25", "123");
            cartao.realizarPagamento(new BigDecimal("6000.00"));
        } catch (PagamentoInvalidoException e) {
            System.out.println("❌ Erro esperado: " + e.getMessage());
        }

        // Demonstração 3: Processamento em lote (polimorfismo)
        System.out.println("\n=== PROCESSAMENTO EM LOTE (POLIMORFISMO) ===\n");

        List<FormaPagamento> lotePagamentos = new ArrayList<>();
        lotePagamentos.add(new CartaoCredito("1111222233334444", "Carlos Santos", "08/26", "456"));
        lotePagamentos.add(new Boleto("00193373700000020000500940144816060680935032",
                LocalDate.now().plusDays(10)));
        lotePagamentos.add(new Pix("+5511888888888", "telefone"));

        BigDecimal valorLote = new BigDecimal("89.90");

        for (FormaPagamento forma : lotePagamentos) {
            System.out.println("Processando: " + forma.getDescricao());
            try {
                forma.realizarPagamento(valorLote);
                System.out.println("✅ Sucesso no processamento!");
            } catch (PagamentoInvalidoException e) {
                System.out.println("❌ Falha no processamento: " + e.getMessage());
            }
            System.out.println("─".repeat(50));
        }

        System.out.println("=== FIM DA DEMONSTRAÇÃO ===");



    }
}
