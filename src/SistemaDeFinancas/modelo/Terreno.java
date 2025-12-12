package SistemaDeFinancas.modelo;

import java.util.Locale;

public class Terreno extends Financiamento{

    private String zonaLocal;
    public Terreno (double valorImovel, int prazoFinanciamento, double taxaJurosAnual, String zonaLocal) {
        super(valorImovel, prazoFinanciamento, taxaJurosAnual);
        this.zonaLocal = zonaLocal;
    }

    @Override
    public double calcularPagamentoMensal() {
        return (this.valorDoImovel / (this.prazoDoFinanciamento * 12)) * (1 + (this.jurosAnual / 12) + 1.02);
    }

    @Override
    public String toString(){
        return super.toString() + String.format(Locale.US,
                "Tipo: Terreno\n" +
                "Zona Local: %s%n",
                this.zonaLocal);
    }
    public String getZonaLocal() {
        return zonaLocal;
    }
}
//Uso do Locale por problemas de formatação, foi o unico jeito que encontrei para não bugar.w
