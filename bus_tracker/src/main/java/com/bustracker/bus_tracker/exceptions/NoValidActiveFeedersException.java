package com.bustracker.bus_tracker.exceptions;

public class NoValidActiveFeedersException extends RuntimeException {
    public NoValidActiveFeedersException(){super("Não há dados recentes VÁLIDOS no banco de dados!");}
    public NoValidActiveFeedersException(String message){super(message);}
}