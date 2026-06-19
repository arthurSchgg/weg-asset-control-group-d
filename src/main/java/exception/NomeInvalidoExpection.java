package exception;

public class NomeInvalidoExpection extends RuntimeException {
    public NomeInvalidoExpection(String message) {
        super("Nome Inválido: "+message);
    }
}
