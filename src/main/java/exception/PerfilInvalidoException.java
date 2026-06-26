package exception;

public class PerfilInvalidoException extends RuntimeException {
    public PerfilInvalidoException(String message) {
        super("Acesso de Perfil Inválido: "+message);
    }
}
