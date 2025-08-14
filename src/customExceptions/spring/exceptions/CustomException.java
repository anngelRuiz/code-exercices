package customExceptions.spring.exceptions;

public class CustomException extends RuntimeException {
    public CustomException(String message){
        super(message);
    }
}
