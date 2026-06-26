package exception;

public class AutenticacaoException extends RuntimeException {
    public AutenticacaoException() {
        super("Falha na Autenticação");
    }
}
