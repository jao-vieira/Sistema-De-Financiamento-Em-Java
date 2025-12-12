package SistemaDeFinancas.modelo;

import SistemaDeFinancas.util.AumentoMaiorDoQueJurosException;

import java.util.Locale;

public class Casa extends Financiamento {

    private int areaCasa;
    private int areaTerreno;
    public Casa(double valorImovel, int prazoFinanciamento, double taxaJurosAnual, int areaCasa, int areaTerreno) {
        super(valorImovel, prazoFinanciamento, taxaJurosAnual);
        this.areaCasa = areaCasa;
        this.areaTerreno = areaTerreno;

    }

    private void validarAcrescimo() throws AumentoMaiorDoQueJurosException {
        double acrescimo = 80;

        double taxaMensal = (this.jurosAnual / 100 / 12);
        double jurosMensal = this.valorDoImovel * taxaMensal;

        double metadeJuros = jurosMensal / 2;

        if (acrescimo > metadeJuros) {
            throw new AumentoMaiorDoQueJurosException("O valor do acréscimo é maior que a metade da taxa de juros!");
        }
    }

    @Override
    public double calcularPagamentoMensal() {
        this.validarAcrescimo();

        double parcelaCasa = (this.valorDoImovel / (this.prazoDoFinanciamento * 12)) * (1 + (this.jurosAnual / 12));
        double valorSeguro = parcelaCasa + 80;
        return valorSeguro;
    }
    @Override
    public String toString() {
        return super.toString() + String.format(Locale.US ,
                "Tipo: Casa\n" +
                "Area da Casa: %d m²\n" +
                "Area do Terreno: %d m²\n",
                this.areaCasa,
                this.areaTerreno);
    }

    public int getAreaCasa() {
        return areaCasa;
    }

    public int getAreaTerreno() {
        return areaTerreno;
    }
}

//uso do Locale mais uma vez por problemas com formatação.
