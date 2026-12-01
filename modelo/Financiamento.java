package modelo;

import java.io.Serializable;
import java.util.Locale;

// Serializable permite gravar os objetos em arquivo (as subclasses herdam isso)
public abstract class Financiamento implements Serializable {

    // numero de versao da classe usado na serializacao
    private static final long serialVersionUID = 1L;

    // atributos
    private double valorImovel;
    private int prazoFinanciamento;
    private double taxaJurosAnual;

    // construtor
    public Financiamento(double valorImovel, int prazoFinanciamento, double taxaJurosAnual) {
        this.valorImovel = valorImovel;
        this.prazoFinanciamento = prazoFinanciamento;
        this.taxaJurosAnual = taxaJurosAnual;
    }

    // calculo padrao da parcela com juros, usado tambem pelas subclasses
    protected double calcularParcelaComJuros() {
        return (this.valorImovel / (this.prazoFinanciamento * 12))
                * (1 + (this.taxaJurosAnual / 12));
    }

    // cada subclasse decide sua formula de parcela 
    public abstract double calcularPagamentoMensal();

    // pega o resultado de calcularPagamentoMensal(), que e polimorfico
    public double calcularTotalPagamento() {
        return calcularPagamentoMensal() * this.prazoFinanciamento * 12;
    }

    public int getPrazoFinanciamento(){
        return this.prazoFinanciamento;
    }

    public double getValorImovel() {
        return this.valorImovel;
    }

    public double getTaxaJurosAnual() {
        return this.taxaJurosAnual;
    }

    public void mostrarDados() {
        System.out.println("Tipo: " + this.getClass().getSimpleName());
        Locale brasil = new Locale("pt", "BR");
        System.out.printf(brasil, "Valor do imovel: R$ %,.2f%n", this.valorImovel);
        System.out.printf(brasil, "Valor total do financiamento: R$ %,.2f%n", calcularTotalPagamento());
        System.out.println("Prazo de pagamento do imóvel: " + this.prazoFinanciamento);
        System.out.println("Taxa anual de financiamento: " + this.taxaJurosAnual);
    }

    // monta uma linha com os dados para o arquivo de texto (campos separados por ;)
    public String gerarLinhaTexto() {
        return this.getClass().getSimpleName() + ";" + this.valorImovel + ";"
                + this.prazoFinanciamento + ";" + this.taxaJurosAnual;
    }
}
