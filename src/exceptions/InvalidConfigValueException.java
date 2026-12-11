package exceptions;

public class InvalidConfigValueException extends RuntimeException {
    public InvalidConfigValueException(String message) {
        super("Valor de " + message + " é inválido.");
    }
}
