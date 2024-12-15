package be.kdg.integ5.lobby.exceptions;

public class PlayerNotInQueueException extends RuntimeException{
    public PlayerNotInQueueException(String message) {
        super(message);
    }
}
