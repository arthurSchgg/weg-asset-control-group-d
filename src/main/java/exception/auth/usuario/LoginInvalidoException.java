package exception.auth.usuario;

public class LoginInvalidoException extends RuntimeException {
    public LoginInvalidoException(String message) {
        super("Login Inválido: "+message);
    }
}
