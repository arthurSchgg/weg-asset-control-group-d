package exception;

public class VinculoEntidadeException extends RuntimeException {
    public VinculoEntidadeException(String message) {
        super("Erro no vínculo entre entidades: "+message);
    }
}
