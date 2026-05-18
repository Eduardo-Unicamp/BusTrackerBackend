package com.bustracker.bus_tracker.exceptions;

public class RequiredFieldsAreNullException extends IllegalArgumentException{
    public RequiredFieldsAreNullException(){super("Alguns campos obrigatórios estão vazios(null)");}
    public RequiredFieldsAreNullException(String message){super(message);}
}
