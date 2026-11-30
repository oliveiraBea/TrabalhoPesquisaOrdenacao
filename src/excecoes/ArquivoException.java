package excecoes;

public class ArquivoException extends Exception {

    private static final long serialVersionUID = 1L;

    public ArquivoException(String mensagem) {
        super(mensagem);
    }

    public ArquivoException(String mensagem, Throwable causa) {
        super(mensagem, causa);
    }
}
