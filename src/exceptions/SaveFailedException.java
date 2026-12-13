package exceptions;

public class SaveFailedException extends RuntimeException {
    public SaveFailedException() {
        super("Erro ao salvar informações.");
    }
}
