package exception;

public class SensorInvalidoException extends RuntimeException {
    public SensorInvalidoException(String message) {
        super("Erro: "+message);
    }
}
