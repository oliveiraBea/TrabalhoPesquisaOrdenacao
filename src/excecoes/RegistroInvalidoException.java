package excecoes;

public class RegistroInvalidoException extends Exception {

    private static final long serialVersionUID = 1L;

    public RegistroInvalidoException(String mensagem) {
        super(mensagem);
    }

    public RegistroInvalidoException(String mensagem, Throwable causa) {
        super(mensagem, causa);
    }
}
