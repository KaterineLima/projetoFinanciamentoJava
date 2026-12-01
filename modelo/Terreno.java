package modelo;

public class Terreno extends Financiamento {

    private static final long serialVersionUID = 1L;

    // + risco sobre a parcela ja calculada com juros
    private static final double ACRESCIMO_RISCO = 1.02;

    // atributo especifico do Terreno
    private String tipoZona;

    public Terreno(double valorImovel, int prazoFinanciamento, double taxaJurosAnual, String tipoZona) {
        super(valorImovel, prazoFinanciamento, taxaJurosAnual);
        this.tipoZona = tipoZona;
    }

    public String getTipoZona() {
        return this.tipoZona;
    }

    // calculo comum do pai e aplica o acrescimo de 2%
    @Override
    public double calcularPagamentoMensal() {
        return calcularParcelaComJuros() * ACRESCIMO_RISCO;
    }

    @Override
    public void mostrarDados() {
        super.mostrarDados();
        System.out.println("Tipo de zona: " + this.tipoZona);
    }

    // linha do pai + atributo especifico do Terreno
    @Override
    public String gerarLinhaTexto() {
        return super.gerarLinhaTexto() + ";" + this.tipoZona;
    }
}
