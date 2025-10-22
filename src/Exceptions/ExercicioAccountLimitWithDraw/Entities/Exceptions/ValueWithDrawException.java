package Exceptions.ExercicioAccountLimitWithDraw.Entities.Exceptions;

public class ValueWithDrawException extends RuntimeException{
    public ValueWithDrawException(String message) {
        super(message);
    }
}
