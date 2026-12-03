package exceptions;

public class NotEnoughDataReceivedException extends Exception {
    public NotEnoughDataReceivedException() {
        super("Sobrou nada pro beta");
    }
}
