package SistemaDeFinancas.util;

import java.util.InputMismatchException;
import java.util.Scanner;

public class InterfaceUser {
    Scanner sc = new Scanner(System.in);

    //Solicita ao usuário o Valor, Prazo e Taxa, e faz a validação das informações, mesma lógica aplicada para vagas, andares e zona do local.
    public double pedirValor() {
        double valor = 0;
        while (true) {
            System.out.print("\nDigite o valor do imóvel: ");
            try {
                valor = sc.nextDouble();
                sc.nextLine();
                if (valor > 0) {
                    return valor;
                } else {
                    System.out.println("INFORME UM VALOR VÁLIDO!");
                }
            } catch (InputMismatchException ex) {
                System.out.println("ERRO AO SIMULAR VALOR!");
                sc.nextLine();
            }
        }
    }

    public int pedirPrazoFinanciamento() {
        int prazo = 0;
        while (true) {
            System.out.print("Digite o prazo do financiamento: ");
            try {
                prazo = sc.nextInt();
                sc.nextLine();
                if (prazo > 0) {
                    return prazo;
                } else {
                    System.out.println("INFORME UM PRAZO VÁLIDO!");
                }
            } catch (InputMismatchException ex) {
                System.out.println("\n AO SIMULAR PRAZO!");
                sc.nextLine();
            }
        }
    }

    public double pedirTaxa() {
        double taxa = 0.0;

        while (true) {
            System.out.print("Digite o valor do Taxa: ");
            try {
                taxa = sc.nextDouble();
                sc.nextLine();
                if (taxa > 0.0 && taxa < 100.0) {
                    return taxa;
                } else {
                    System.out.println("INFORME UMA TAXA VÁLIDA!");
                }
            } catch (InputMismatchException ex) {
                System.out.println("\nERRO AO SIMULAR TAXA!");
                sc.nextLine();
            }
        }
    }

    public int pedirAreaConstruida() {
        int area = 0;
        while (true) {
            System.out.print("Digite a area da casa: ");
            try {
                area = sc.nextInt();
                sc.nextLine();
                if (area > 0) {
                    return area;
                } else {
                    System.out.println("INFORME UMA AREA VÁLIDA!");
                }
            } catch (InputMismatchException ex) {
                System.out.println("\nERRO AO SIMULAR AREA!");
                sc.nextLine();
            }
        }
    }

    public int pedirAreaTerreno() {
        int terreno = 0;

        while (true) {
            System.out.print("Digite a area do terreno: ");
            try {
                terreno = sc.nextInt();
                sc.nextLine();
                if (terreno > 0) {
                    return terreno;
                } else {
                    System.out.println("INFORME UMA AREA VÁLIDA!");
                }
            } catch (InputMismatchException ex) {
                System.out.println("\nERRO AO SIMULAR TERRENO!");
                sc.nextLine();
            }
        }
    }

    public int pedirVagaGaragem() {
        int garagem = 0;
        while (true) {
            System.out.print("Digite o numero da vaga: ");
            try {
                garagem = sc.nextInt();
                sc.nextLine();
                if (garagem > 0) {
                    return garagem;
                } else {
                    System.out.println("Informe um numero da vaga da garagem!");
                }
            } catch (InputMismatchException ex) {
                System.out.println("\nERRO AO SIMULAR VAGAS!");
                sc.nextLine();
            }
        }
    }

    public int pedirNumeroAndar() {
        int numeroAndar = 0;
        while (true) {
            System.out.print("Digite o numero do andar: ");
            try {
                numeroAndar = sc.nextInt();
                sc.nextLine();
                if (numeroAndar >= 0) {
                    return numeroAndar;
                } else {
                    System.out.println("INFORME UM ANDAR VÁLIDO!");
                }
            } catch (InputMismatchException ex) {
                System.out.println("\nERRO AO SIMULAR ANDAR!");
                sc.nextLine();
            }
        }
    }

    public String pedirZonaLocal() {
        String zonaLocal;
        while (true) {
            System.out.print("Digite o zona local do terreno (Comercial ou Residêncial) : ");
            zonaLocal = sc.nextLine();
            if (zonaLocal != null) {
                return zonaLocal;
            } else {
                System.out.println("\nINFORME UMA ZONAL LOCAL VÁLIDA!");
            }
        }
    }
}