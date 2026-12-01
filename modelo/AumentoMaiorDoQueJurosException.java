package modelo;

// excecao verificada (filha de Exception), no mesmo modelo dos exemplos da aula 7
public class AumentoMaiorDoQueJurosException extends Exception {

    public AumentoMaiorDoQueJurosException(String mensagem) {
        super(mensagem);
    }
}
