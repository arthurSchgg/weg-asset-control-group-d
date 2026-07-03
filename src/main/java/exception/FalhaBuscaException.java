package exception;

public class FalhaBuscaException extends Exception {
    public FalhaBuscaException(String message) {
        super("Erro ao Buscar Conteúdo: "+message);
    }
}
