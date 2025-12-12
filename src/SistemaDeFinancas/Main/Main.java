package SistemaDeFinancas.Main;

import SistemaDeFinancas.modelo.Casa;
import SistemaDeFinancas.modelo.Apartamento;
import SistemaDeFinancas.modelo.Terreno;
import SistemaDeFinancas.modelo.Financiamento;
import SistemaDeFinancas.util.Gerenciador;
import SistemaDeFinancas.util.InterfaceUser;

import java.sql.SQLOutput;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Financiamento> listaDeFinanciamentos = Gerenciador.lerFinanciamentos();
        InterfaceUser interfaceusuario =  new InterfaceUser();

        System.out.println("[ -- SISTEMA DE FINANCIAMENTOS -- ]");

        //informa se a lista esta vazia, caso não esteja o else imprime o relatório.
        if (listaDeFinanciamentos.isEmpty()) {
            System.out.println("\nA LISTA ESTÁ VAZIA. POR FAVOR INSIRA UM CADASTRO\n");
        } else{
            System.out.println("DADOS CARREGADOS \n" + listaDeFinanciamentos.toString());
        }

        System.out.println("[ -- FINANCIAMENTO CASA -- ]");
        double valorImovel = interfaceusuario.pedirValor();
        int prazoFinanciamento = interfaceusuario.pedirPrazoFinanciamento();
        double taxaJurosAnual = interfaceusuario.pedirTaxa();
        int areaConstruida = interfaceusuario.pedirAreaConstruida();
        int areaTerreno = interfaceusuario.pedirAreaTerreno();

        Financiamento casa = new Casa(valorImovel, prazoFinanciamento, taxaJurosAnual, areaConstruida, areaTerreno);
        listaDeFinanciamentos.add(casa);

        System.out.println("\n[ -- FINANCIAMENTO APARTAMENTO -- ]");
        double valorApartamento = interfaceusuario.pedirValor();
        int prazoFinanciamentoAp = interfaceusuario.pedirPrazoFinanciamento();
        double taxaJurosAnualAp = interfaceusuario.pedirTaxa();
        int vagasGaragem = interfaceusuario.pedirVagaGaragem();
        int numeroAndar = interfaceusuario.pedirNumeroAndar();

        Financiamento apartamento = new Apartamento(valorApartamento, prazoFinanciamentoAp, taxaJurosAnualAp, vagasGaragem, numeroAndar);
        listaDeFinanciamentos.add(apartamento);

        System.out.println("\n[ -- FINANCIAMENTO TERRENO -- ]");
        double valorterreno = interfaceusuario.pedirValor();
        int prazoFinanciamentoterreno = interfaceusuario.pedirPrazoFinanciamento();
        double taxaJurosAnualterreno = interfaceusuario.pedirTaxa();
        String zonaLocal = interfaceusuario.pedirZonaLocal().trim();


        Financiamento terreno = new Terreno(valorterreno, prazoFinanciamentoterreno, taxaJurosAnualterreno, zonaLocal);
        listaDeFinanciamentos.add(terreno);

        //Cria um loop que percorre a lista e imprime todos os financiamentos, com o try/catch faz a verificação e cuida dos erros.
        for( int i = 0; i < listaDeFinanciamentos.size(); i++ ) {
            Financiamento financiamento = listaDeFinanciamentos.get(i);

            try {
                double valorMensal = financiamento.calcularPagamentoMensal();

                System.out.println("\nFINANCIAMENTO " + (i + 1));
                System.out.println(financiamento.toString());
                //imprime o valor mensal e total.
                System.out.printf("VALOR MENSAL: R$ %.2f\n", valorMensal);
                System.out.printf("VALOR TOTAL: R$ %.2f\n", financiamento.getcalcularTotal());

            } catch (Exception ex) {
                System.out.println("\nFALHA AO CALCULAR FINANCIAMENTO");
                System.out.print(financiamento.toString());
                System.out.println("ERRO:" + " " + ex.getMessage());
            }
        }

        //Cria um loop que passa por todos os valores da lista e faz a soma.
        double valorTotalImoveis = 0.0;
        double valorTotalFinanciamento = 0.0;

        for(Financiamento finan : listaDeFinanciamentos){
            valorTotalImoveis = valorTotalImoveis + finan.getValorDoImovel();
            try {
                valorTotalFinanciamento = valorTotalFinanciamento + finan.getcalcularTotal();
            } catch (Exception e) {
                System.out.println("FALHA:" + " " + e.getMessage());
            }
        }

        System.out.println("\n[-- RELATÓRIO FINAL --]");

        //Salva em arquivo csv ou txt, optei por deixa-lo pois não entendi muito bem a ultima etapa do projeto
        Gerenciador.salvarFinanciamentos(listaDeFinanciamentos);
        System.out.println("ARQUIVO TXT SALVO COM SUCESSO!");
        //salva em arquivo binario ou serializado assim como pede na ultima etapa.
        Gerenciador.salvarFinanciamentoSerializado(listaDeFinanciamentos);
        System.out.println("ARQUIVO SERIALIZADO SALVO COM SUCESSO!");

    }
}
