package exception;

public class PassengerNotFoundException extends Throwable {
    public PassengerNotFoundException(String message){
        super(message);
    }
}
