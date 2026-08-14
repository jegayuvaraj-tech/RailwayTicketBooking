package exception;

public class NoSeatAvailableException extends Throwable {
    public NoSeatAvailableException(String message){
        super(message);
    }
}
