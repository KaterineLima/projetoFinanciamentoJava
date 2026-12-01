package modelo;

public class Casa extends Financiamento {

    private static final long serialVersionUID = 1L;

    // valor fixo do seguro (acrescimo) cobrado em cada parcela
    private static final double VALOR_SEGURO = 240;

    // atributos especificos da Casa
    private double areaConstruida;
    private double tamanhoTerreno;

    public Casa(double valorImovel, int prazoFinanciamento, double taxaJurosAnual,
                double areaConstruida, double tamanhoTerreno) {
        super(valorImovel, prazoFinanciamento, taxaJurosAnual);
        this.areaConstruida = areaConstruida;
        this.tamanhoTerreno = tamanhoTerreno;
    }

    public double getAreaConstruida() {
        return this.areaConstruida;
    }

    public double getTamanhoTerreno() {
        return this.tamanhoTerreno;
    }

    // valor dos juros embutidos em cada parcela (sem o seguro)
    private double calcularJurosMensalidade() {
        double parcelaSemJuros = getValorImovel() / (getPrazoFinanciamento() * 12);
        return parcelaSemJuros * (getTaxaJurosAnual() / 12);
    }

    // regra do banco: o acrescimo nao pode passar da metade dos juros da mensalidade
    public void validarAcrescimo() throws AumentoMaiorDoQueJurosException {
        double metadeJuros = calcularJurosMensalidade() / 2;

        if (VALOR_SEGURO > metadeJuros) {
            throw new AumentoMaiorDoQueJurosException(String.format(
                    "O acrescimo de R$ %.2f e maior do que a metade dos juros da mensalidade (R$ %.2f).",
                    VALOR_SEGURO, metadeJuros));
        }
    }

    // usa calculo comum do pai e soma o seguro:
    @Override
    public double calcularPagamentoMensal() {
        return calcularParcelaComJuros() + VALOR_SEGURO;
    }

    @Override
    public void mostrarDados() {
        super.mostrarDados();
        System.out.println("Area construida: " + this.areaConstruida + " m2");
        System.out.println("Tamanho do terreno: " + this.tamanhoTerreno + " m2");

        // se a regra for violada, a excecao e capturada e vira um aviso na tela
        try {
            validarAcrescimo();
        } catch (AumentoMaiorDoQueJurosException e) {
            System.out.println("Atencao: " + e.getMessage());
        }
    }

    // linha do pai + atributos especificos da Casa
    @Override
    public String gerarLinhaTexto() {
        return super.gerarLinhaTexto() + ";" + this.areaConstruida + ";" + this.tamanhoTerreno;
    }
}
