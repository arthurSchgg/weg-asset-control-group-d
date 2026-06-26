package exception;

public class CodigoInvalidoException extends RuntimeException{
    public CodigoInvalidoException(String message) {
        super("Código Inválido: "+message);
    }
}
