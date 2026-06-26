package exception;

public class SenhaInvalidaException extends RuntimeException {
    public SenhaInvalidaException(String message) {
        super("Senha Inválida: "+message);
    }
}
