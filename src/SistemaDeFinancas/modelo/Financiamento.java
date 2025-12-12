package SistemaDeFinancas.modelo;

import java.io.Serializable;
import java.util.Locale;

public abstract class Financiamento implements Serializable {
    protected double valorDoImovel;
    protected int prazoDoFinanciamento;
    protected double jurosAnual;

    public Financiamento(double valorImovel, int prazoFinanciamento, double taxaJurosAnual) {
        this.valorDoImovel = valorImovel;
        this.prazoDoFinanciamento = prazoFinanciamento;
        this.jurosAnual = taxaJurosAnual;
    }
    //Calcula o pagamento mensal do imóvel.
    public abstract double calcularPagamentoMensal();

    //Calcula o valor total do financiamento.
    public double calcularTotal() {
        return calcularPagamentoMensal() * prazoDoFinanciamento * 12;
    }

    public double getValorDoImovel() {
        return valorDoImovel;
    }

    public double getcalcularTotal() {

        return calcularTotal();
    }
    //formatação do relatório. adicionei no começo o Locale.US,
    // pois estava ocorrendo um erro de formatação, sei que não é uma boa prática, mas foi o único jeito de corrigir
    public String toString() {
        return String.format( Locale.US,
        "\nFINANCIAMENTO: " +
                "Valor do Imóvel: R$ %.2f\n" +
                "Prazo do Financiamento: %d meses\n" + "Taxa de Juros Anual: %.2f%%\n",
                this.valorDoImovel,
                this.prazoDoFinanciamento,
                this.jurosAnual);
    }

    public double getJurosAnual() {
        return jurosAnual;
    }

    public int getPrazoDoFinanciamento() {
        return prazoDoFinanciamento;
    }
}

