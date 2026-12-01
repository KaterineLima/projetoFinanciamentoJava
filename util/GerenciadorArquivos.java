package util;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import modelo.Financiamento;

// grava e le os financiamentos em arquivos
public class GerenciadorArquivos {

    // grava uma linha de texto para cada financiamento
    public static void salvarTexto(ArrayList<Financiamento> financiamentos, String nomeArquivo) {
        // try-with-resources: o arquivo e fechado automaticamente no final
        try (PrintWriter arquivo = new PrintWriter(new FileWriter(nomeArquivo))) {
            for (Financiamento fin : financiamentos) {
                arquivo.println(fin.gerarLinhaTexto());
            }
            System.out.println("Arquivo de texto gravado: " + nomeArquivo);
        } catch (IOException ioe) {
            System.out.println("Erro ao gravar o arquivo de texto: " + ioe.getMessage());
        }
    }

    // le o arquivo de texto linha a linha e mostra na tela
    public static void lerTexto(String nomeArquivo) {
        try (BufferedReader arquivo = new BufferedReader(new FileReader(nomeArquivo))) {
            String linha = arquivo.readLine();

            // readLine() devolve null quando o arquivo acaba
            while (linha != null) {
                System.out.println(linha);
                linha = arquivo.readLine();
            }
        } catch (IOException ioe) {
            System.out.println("Erro ao ler o arquivo de texto: " + ioe.getMessage());
        }
    }

    // arquivo serializado

    // grava a lista inteira de objetos em um arquivo binario
    public static void salvarSerializado(ArrayList<Financiamento> financiamentos, String nomeArquivo) {
        try (ObjectOutputStream arquivo = new ObjectOutputStream(new FileOutputStream(nomeArquivo))) {
            arquivo.writeObject(financiamentos);
            System.out.println("Arquivo gravado: " + nomeArquivo);
        } catch (IOException ioe) {
            System.out.println("Erro ao gravar o arquivo: " + ioe.getMessage());
        }
    }

    // le a lista de objetos de volta do arquivo binario
    
    @SuppressWarnings("unchecked")
    public static ArrayList<Financiamento> lerSerializado(String nomeArquivo) {
        ArrayList<Financiamento> financiamentos = new ArrayList<Financiamento>();

        try (ObjectInputStream arquivo = new ObjectInputStream(new FileInputStream(nomeArquivo))) {
            // readObject() devolve um Object, entao convertemos para a lista
            financiamentos = (ArrayList<Financiamento>) arquivo.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Erro ao ler o arquivo serializado: " + e.getMessage());
        }

        return financiamentos;
    }
}
