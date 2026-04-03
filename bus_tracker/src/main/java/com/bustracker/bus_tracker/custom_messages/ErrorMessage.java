package com.bustracker.bus_tracker.custom_messages;

public class ErrorMessage {
    String message;
    String type;

    public ErrorMessage(String message, String type){
        this.message=message;
        this.type=type;
    }


    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}
