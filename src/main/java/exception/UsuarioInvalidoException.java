package exception;

public class UsuarioInvalidoException extends Exception {
    public UsuarioInvalidoException(String message) {
        super("Usuário Inválido: "+message);
    }
}
