package exception;

public class ValorInvalidoException extends RuntimeException {
    public ValorInvalidoException(String message) {
        super("Valor Inválido: "+message);
    }
}
