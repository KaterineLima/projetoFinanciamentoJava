package util;

import java.util.Scanner;

public class InterfaceUsuario {

    private static final String Red = "\u001B[31m";
    private static final String corNormal = "\u001B[0m";

    // maior taxa anual aceita: 1,0 = 100% ao ano
    private static final double TAXA_MAXIMA = 1.0;

    private Scanner teclado = new Scanner(System.in);

    public double pedirValorImovel() {
        double valor = 0;

        do {
            try {
                System.out.print("Insira o valor do imóvel (R$, ex.: 500000): ");
                // le a linha inteira; troca virgula por ponto p/ aceitar 0,1 e 0.1
                valor = Double.parseDouble(teclado.nextLine().replace(",", "."));

                if (valor <= 0) {
                    System.out.println(Red + "Erro: O valor do imóvel deve ser maior que zero. Tente novamente." + corNormal);
                }
            } catch (NumberFormatException e) {
                // cai aqui se a linha nao for um numero (ex.: "abc", "300 a")
                System.out.println(Red + "Erro: digite apenas números. Tente novamente." + corNormal);
            }
        } while (valor <= 0);

        return valor;
    }

    public int pedirPrazoFinanciamento() {
        int prazo = 0;

        do {
            try {
                System.out.print("Prazo do financiamento (anos): ");
                // trim() tira espacos sobrando, pois o parseInt nao aceita espacos
                prazo = Integer.parseInt(teclado.nextLine().trim());

                if (prazo <= 0) {
                    System.out.println(Red + "Erro: o prazo do financiamento deve ser positivo. Tente novamente." + corNormal);
                }
            } catch (NumberFormatException e) {
                System.out.println(Red + "Erro: digite um número inteiro de anos. Tente novamente." + corNormal);
            }
        } while (prazo <= 0);

        return prazo;
    }

    public double pedirTaxaJuros() {
        double taxa = 0;

        do {
            try {
                System.out.print("Taxa de juros anual (ex.: 0,10 para 10%): ");
                taxa = Double.parseDouble(teclado.nextLine().replace(",", "."));

                if (taxa <= 0) {
                    System.out.println(Red + "Erro: a taxa de juros deve ser positiva. Tente novamente." + corNormal);
                } else if (taxa > TAXA_MAXIMA) {
                    System.out.println(Red + "Erro: a taxa deve ser digitada em decimal, não em porcentagem. "
                            + "Para 10% ao ano, digite 0,1 (e não 10). O máximo é 1,0 (100% ao ano). Tente novamente." + corNormal);
                }
            } catch (NumberFormatException e) {
                System.out.println(Red + "Erro: digite um número decimal (ex.: 0,10). Tente novamente." + corNormal);
            }
        } while (taxa <= 0 || taxa > TAXA_MAXIMA);

        return taxa;
    }

    public double pedirAreaConstruida() {
        double area = 0;

        do {
            try {
                System.out.print("Area construida (m2): ");
                area = Double.parseDouble(teclado.nextLine().replace(",", "."));

                if (area <= 0) {
                    System.out.println(Red + "Erro: a area construida deve ser positiva. Tente novamente." + corNormal);
                }
            } catch (NumberFormatException e) {
                System.out.println(Red + "Erro: digite apenas números. Tente novamente." + corNormal);
            }
        } while (area <= 0);

        return area;
    }

    public double pedirTamanhoTerreno() {
        double tamanho = 0;

        do {
            try {
                System.out.print("Tamanho do terreno (m2): ");
                tamanho = Double.parseDouble(teclado.nextLine().replace(",", "."));

                if (tamanho <= 0) {
                    System.out.println(Red + "Erro: o tamanho do terreno deve ser positivo. Tente novamente." + corNormal);
                }
            } catch (NumberFormatException e) {
                System.out.println(Red + "Erro: digite apenas números. Tente novamente." + corNormal);
            }
        } while (tamanho <= 0);

        return tamanho;
    }
}
