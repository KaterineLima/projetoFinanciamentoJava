package main;

import java.util.ArrayList;
import modelo.Apartamento;
import modelo.Casa;
import modelo.Financiamento;
import modelo.Terreno;
import util.GerenciadorArquivos;
import util.InterfaceUsuario;

public class Main {
    public static void main(String[] args) {
        InterfaceUsuario ui = new InterfaceUsuario();

        ArrayList<Financiamento> financiamentos = new ArrayList<Financiamento>();

        // pede os dados ao usuario somente para este primeiro financiamento
        double valor = ui.pedirValorImovel();
        int prazo = ui.pedirPrazoFinanciamento();
        double taxa = ui.pedirTaxaJuros();
        double areaConstruida = ui.pedirAreaConstruida();
        double tamanhoTerreno = ui.pedirTamanhoTerreno();
        financiamentos.add(new Casa(valor, prazo, taxa, areaConstruida, tamanhoTerreno));

        // demais financiamentos com dados fixos direto no codigo p exibir
        financiamentos.add(new Casa(350000, 15, 0.09, 120, 300));
        financiamentos.add(new Apartamento(600000, 20, 0.08, 2, 10));
        financiamentos.add(new Apartamento(450000, 12, 0.11, 1, 5));
        financiamentos.add(new Terreno(200000, 8, 0.12, "Residencial"));

        double somaValoresImoveis = 0;
        double somaValoresFinanciamentos = 0;

        int numero = 1;

        for (Financiamento f : financiamentos) {            
            System.out.println("-----------------------------------------------");
            System.out.println();
            System.out.println("Financiamento " + numero + ": " );
            f.mostrarDados();
            somaValoresImoveis += f.getValorImovel();
            somaValoresFinanciamentos += f.calcularTotalPagamento();
            numero++;
        }

        System.out.println("-----------------------------------------------");
        System.out.println();
        System.out.printf("Soma dos valores dos imoveis: R$ %.2f%n", somaValoresImoveis);
        System.out.printf("Soma dos valores dos financiamentos: R$ %.2f%n", somaValoresFinanciamentos);
        System.out.println();

        // ---------- arquivo de texto: grava e depois le ----------
        System.out.println("-----------------------------------------------");
        System.out.println();
        GerenciadorArquivos.salvarTexto(financiamentos, "financiamentos.txt");
        System.out.println("Conteudo lido do arquivo de texto:");
        GerenciadorArquivos.lerTexto("financiamentos.txt");
        System.out.println();

        // ---------- arquivo serializado: grava e depois le ----------
        GerenciadorArquivos.salvarSerializado(financiamentos, "financiamentos.dat");
        ArrayList<Financiamento> recuperados = GerenciadorArquivos.lerSerializado("financiamentos.dat");

        System.out.println("Financiamentos lidos do arquivo serializado:");
        for (Financiamento f : recuperados) {
            System.out.printf("%s - Valor do imovel: R$ %.2f - Valor do financiamento: R$ %.2f%n",
                    f.getClass().getSimpleName(), f.getValorImovel(), f.calcularTotalPagamento());
        }
        System.out.println();
    }
}
