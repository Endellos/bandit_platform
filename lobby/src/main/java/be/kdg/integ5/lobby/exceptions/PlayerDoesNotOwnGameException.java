package be.kdg.integ5.lobby.exceptions;

public class PlayerDoesNotOwnGameException extends RuntimeException{
    public PlayerDoesNotOwnGameException(String message) {
        super(message);
    }
}
