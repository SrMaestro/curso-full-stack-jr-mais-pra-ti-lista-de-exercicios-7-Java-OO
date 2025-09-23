package Exercicio04;

import java.util.ArrayList;
import java.util.List;

public class Teste {
    public static void main(String[] args) {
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

    }
}
