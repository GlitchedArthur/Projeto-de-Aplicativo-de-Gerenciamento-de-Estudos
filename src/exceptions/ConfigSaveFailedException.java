package exceptions;

public class ConfigSaveFailedException extends RuntimeException {
    public ConfigSaveFailedException() {
        super("Erro ao salvar as configurações do usuário.");
    }
}
