package exception.entity.usuario;

public class EditarEntidadeException extends RuntimeException {
    public EditarEntidadeException(String entidadeTipo) {
        super("Erro ao Editar ");
    }
}
