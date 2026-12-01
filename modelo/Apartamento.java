package modelo;

public class Apartamento extends Financiamento {

    private static final long serialVersionUID = 1L;

    // atributos especificos do Apartamento
    private int vagasGaragem;
    private int andar;

    public Apartamento(double valorImovel, int prazoFinanciamento, double taxaJurosAnual,
                        int vagasGaragem, int andar) {
        super(valorImovel, prazoFinanciamento, taxaJurosAnual);
        this.vagasGaragem = vagasGaragem;
        this.andar = andar;
    }

    public int getVagasGaragem() {
        return this.vagasGaragem;
    }

    public int getAndar() {
        return this.andar;
    }

    // abstrato c formula exigida pelo Banco
    @Override
    public double calcularPagamentoMensal() {
        double totalPagamento = getValorImovel() * (1 + (getTaxaJurosAnual() * getPrazoFinanciamento()));
        return totalPagamento / (getPrazoFinanciamento() * 12);
    }

    @Override
    public void mostrarDados() {
        super.mostrarDados();
        System.out.println("Vagas de garagem: " + this.vagasGaragem);
        System.out.println("Andar: " + this.andar);
    }

    // linha do pai + atributos especificos do Apartamento
    @Override
    public String gerarLinhaTexto() {
        return super.gerarLinhaTexto() + ";" + this.vagasGaragem + ";" + this.andar;
    }
}
