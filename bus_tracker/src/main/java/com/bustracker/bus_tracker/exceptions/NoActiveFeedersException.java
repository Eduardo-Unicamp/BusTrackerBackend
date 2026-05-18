package com.bustracker.bus_tracker.exceptions;

public class NoActiveFeedersException extends RuntimeException {
    public NoActiveFeedersException(){super("Não há dados recentes no banco de dados!");}
    public NoActiveFeedersException(String message){super(message);}
}