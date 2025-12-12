package SistemaDeFinancas.util;

import SistemaDeFinancas.modelo.Apartamento;
import SistemaDeFinancas.modelo.Casa;
import SistemaDeFinancas.modelo.Financiamento;
import SistemaDeFinancas.modelo.Terreno;
import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Gerenciador {
    private static String ArquivoSalvo = "Financiamentos.csv";
    private static String ArquivoFinanciamentoLista = "Financiamentos.dat";

    //lógica para salvar os arquivos em csv
    public static void salvarFinanciamentos(List<Financiamento> financiamentos) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(ArquivoSalvo))) {
            writer.println("TIPO;VALOR_IMOVEL;PRAZO_MESES;TAXA_ANUAL;TOTAL_FINANCIADO;ATRIBUTO_1;ATRIBUTO_2");

            for(Financiamento fin : financiamentos) {
                String padrao = String.format(Locale.US,"%.2f;%d;%.2f;%.2f",
                        fin.getValorDoImovel(),
                        fin.getPrazoDoFinanciamento() * 12, // Prazo em meses
                        fin.getJurosAnual(),
                        fin.getcalcularTotal());

                if(fin instanceof Casa) {
                    Casa casa = (Casa) fin;
                    padrao = "Casa;" + padrao + String.format(";%d;%d", casa.getAreaCasa(), casa.getAreaTerreno());
                } else if (fin instanceof Apartamento){
                    Apartamento apartamento = (Apartamento) fin;
                    padrao = "Apartamento;" + padrao + String.format(";%d;%d", apartamento.getNumeroAndares(), apartamento.getVagasGaragem());
                } else if(fin instanceof Terreno) {
                    Terreno terreno = (Terreno) fin;
                    padrao = "Terreno;" + padrao + String.format(";%s;", terreno.getZonaLocal());
                }
                writer.println(padrao);
            }
            System.out.println("Seus dados foram salvos em" + " " + ArquivoSalvo);
        } catch (IOException | RuntimeException e) {
            System.out.println("Erro ao salvar o arquivo" + e.getMessage());
        }


    } //Lógica para ler o arquivo salvo.
    public static List<Financiamento> lerFinanciamentos() {
        String arquivo = "Financiamentos.csv";
        List<Financiamento> listaDeFinanciamentosLida = new ArrayList<>();

        if (!new File(arquivo).exists()) {
            return listaDeFinanciamentosLida;
        }
        try(BufferedReader reader = new BufferedReader(new FileReader(arquivo))) {

            reader.readLine();
            String linha;

            while((linha = reader.readLine()) != null) {
                String[] dadosSalvos = linha.split(";");
                if (dadosSalvos.length <5 ) continue;

                String tipoFinanciamento = dadosSalvos[0];
                double valorImovel = Double.parseDouble(dadosSalvos[1].trim());
                int prazoFinanciamento = Integer.parseInt(dadosSalvos[2].trim()) / 12;
                double taxaJuros = Double.parseDouble(dadosSalvos[3].trim());

                if (tipoFinanciamento.equals("Casa")) {
                    int areaCasa = Integer.parseInt(dadosSalvos[5].trim());
                    int areaTerreno = Integer.parseInt(dadosSalvos[6].trim());
                    listaDeFinanciamentosLida.add(new Casa(valorImovel,prazoFinanciamento, taxaJuros, areaCasa, areaTerreno));
                } else if (tipoFinanciamento.equals("Apartamento")) {
                    int numAndares = Integer.parseInt(dadosSalvos[5].trim());
                    int numVaga = Integer.parseInt(dadosSalvos[6].trim());
                    listaDeFinanciamentosLida.add(new Apartamento(valorImovel, prazoFinanciamento, taxaJuros, numAndares, numVaga));
                } else if (tipoFinanciamento.equals("Terreno")) {
                    String local = dadosSalvos[5].trim();
                    listaDeFinanciamentosLida.add(new Terreno(valorImovel, prazoFinanciamento, taxaJuros, local));
                }
            }
            System.out.println("ANÁLISE CONCLUIDA COM SUCESSO!");
        } catch(IOException | NumberFormatException e) {
            System.out.println("Erro ao carregar dado" + e.getMessage());
        } return listaDeFinanciamentosLida;
    }

    //Lógica para salvar o arquivo fazendo a serialização.
    public static void salvarFinanciamentoSerializado(List<Financiamento> financiamentos) {
        try(ObjectOutputStream objectOutputStream = new ObjectOutputStream(new FileOutputStream(ArquivoFinanciamentoLista))) {
            objectOutputStream.writeObject(financiamentos);
            System.out.println("Financiamento serializado com sucesso!" + ArquivoFinanciamentoLista);
        } catch(IOException e) {
            System.out.println("Erro no salvamento do financiamento serializado" + e.getMessage());
            e.printStackTrace();
        }
    }
    public static List<Financiamento> lerFinanciamentosSerializado() {
        List<Financiamento> listaDeFinanciamentoSerializada = new ArrayList<>();

        File arquivo = new File(ArquivoFinanciamentoLista);
        //lógica para fazer o retorno caso a lista esteja vazia.
        if(!arquivo.exists()) {
            return listaDeFinanciamentoSerializada;
        }
        try(ObjectInputStream objectInputStream = new ObjectInputStream(new FileInputStream(ArquivoFinanciamentoLista))) {
            //fazendo um cast
            Object objeto = objectInputStream.readObject();
            if(objeto instanceof List){
                listaDeFinanciamentoSerializada = (List<Financiamento>) objeto;
            } else {
                System.out.println("O Item não pertence ao financiamento!");
            }
            System.out.println("FINANCIAMENTO SERIALIZADO COM SUCESSO!" + ArquivoFinanciamentoLista);
        } catch(IOException | ClassNotFoundException e) {
            System.out.println("Erro ao ler o arquivo!" + e.getMessage());
        } return listaDeFinanciamentoSerializada;
    }
}
