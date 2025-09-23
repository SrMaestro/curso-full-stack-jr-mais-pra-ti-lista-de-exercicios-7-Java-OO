package Exercicios08;

import java.math.BigDecimal;
import java.util.Objects;

public class Pedido {
    private final String id;
    private String cepDestino;           // e.g. "01001-000" ou "01001000"
    private final BigDecimal pesoKg;     // por exemplo, 2.5
    private final BigDecimal valorTotal; // total do pedido (para promo)

    // Estratégia de frete pode ser alterada/injetada no pedido
    private FreteStrategy freteStrategy;

    public Pedido(String id, String cepDestino, BigDecimal pesoKg, BigDecimal valorTotal) {
        this.id = Objects.requireNonNull(id, "id não pode ser nulo");
        this.cepDestino = Objects.requireNonNull(cepDestino, "cepDestino não pode ser nulo");
        this.pesoKg = Objects.requireNonNull(pesoKg, "pesoKg não pode ser nulo");
        this.valorTotal = Objects.requireNonNull(valorTotal, "valorTotal não pode ser nulo");
    }

    public String getId() { return id; }
    public String getCepDestino() { return cepDestino; }
    public void setCepDestino(String cepDestino) { this.cepDestino = cepDestino; }

    public BigDecimal getPesoKg() { return pesoKg; }
    public BigDecimal getValorTotal() { return valorTotal; }

    public FreteStrategy getFreteStrategy() { return freteStrategy; }
    public void setFreteStrategy(FreteStrategy freteStrategy) { this.freteStrategy = freteStrategy; }

    @Override
    public String toString() {
        return "Pedido{id='" + id + "', cepDestino='" + cepDestino + "', pesoKg=" + pesoKg + ", valorTotal=" + valorTotal + "}";
    }
}
