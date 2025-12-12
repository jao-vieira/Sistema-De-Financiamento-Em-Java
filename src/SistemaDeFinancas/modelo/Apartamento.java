package SistemaDeFinancas.modelo;

import java.util.Locale;

public class Apartamento extends Financiamento {

    private int vagasGaragem;
    private int numeroAndares;

    public Apartamento(double valorImovel, int prazoFinanciamento, double taxaJurosAnual, int vagasGaragem, int numeroAndares) {
        super(valorImovel, prazoFinanciamento, taxaJurosAnual);
        this.vagasGaragem = vagasGaragem;
        this.numeroAndares = numeroAndares;
    }

    @Override
    public double calcularPagamentoMensal() {
        double taxaMensal = (this.jurosAnual / 100 / 12);
        int prazoFinanciamentoMeses = prazoDoFinanciamento * 12;

        if (taxaMensal <= 0.0) {
            return this.valorDoImovel / prazoFinanciamentoMeses;
        }
        //Faz o calculo usando o metodo PRICE.
        double fatorialDePrice = Math.pow(1.0 + taxaMensal, prazoFinanciamentoMeses);
        double numeradorDePrice = this.valorDoImovel * taxaMensal * fatorialDePrice;
        double denominadorDePrice = fatorialDePrice - 1.0;

        double parcelaPrice = numeradorDePrice / denominadorDePrice;

        return parcelaPrice;
    }
    @Override
    public String toString() {
        return super.toString() + String.format(Locale.US,
                "Tipo: Apartamento\n" +
                "Número do Andar: %d\n" +
                "Vaga do Estacionamento: %d\n",
                this.numeroAndares,
                this.vagasGaragem);
    }

    public int getVagasGaragem() {
        return vagasGaragem;
    }

    public int getNumeroAndares() {
        return numeroAndares;
    }
}
