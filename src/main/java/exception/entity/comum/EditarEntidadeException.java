package exception.entity.comum;

public class EditarEntidadeException extends RuntimeException {
    public EditarEntidadeException(String entidadeTipo) {
        super("Erro ao Editar ");
    }
}
