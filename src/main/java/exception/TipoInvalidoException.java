package exception;

public class TipoInvalidoException extends RuntimeException {
    public TipoInvalidoException(String message) {
        super("Tipo Inválido: "+message);
    }
}
