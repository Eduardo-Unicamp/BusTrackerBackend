package com.bustracker.bus_tracker.infra;

import com.bustracker.bus_tracker.exceptions.NoActiveFeedersException;
import com.bustracker.bus_tracker.exceptions.NoValidActiveFeedersException;
import com.bustracker.bus_tracker.exceptions.RequiredFieldsAreNullException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@ControllerAdvice
public class RestExceptionHandler extends ResponseEntityExceptionHandler {

    @ExceptionHandler(NoActiveFeedersException.class)
    private ResponseEntity<String> noActiveFeedersHandler(NoActiveFeedersException exception){
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("\"Não há dados recentes no banco de dados!");
    }

    @ExceptionHandler(NoValidActiveFeedersException.class)
    private ResponseEntity<String> NoValidActiveFeedersException(NoValidActiveFeedersException exception){
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Não há dados recentes válidos no banco de dados!");
    }

    @ExceptionHandler(RequiredFieldsAreNullException.class)
    private ResponseEntity<String> RequiredFieldsAreNullException(IllegalArgumentException exception) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body("Alguns campos obrigatótios foram enviados como null!");
    }

}
