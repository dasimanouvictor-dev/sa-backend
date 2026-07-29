package paning.tech.sabackend.controller.advice;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import paning.tech.sabackend.dto.ErrorEntity;

import static org.springframework.http.HttpStatus.BAD_REQUEST;

@ResponseStatus(BAD_REQUEST)
@ControllerAdvice
public class ApplicationControllerAdvice {
    @ExceptionHandler(EntityNotFoundException.class)
    public @ResponseBody ErrorEntity handlerException(EntityNotFoundException exception) {
        return new ErrorEntity(null, exception.getMessage());
    }
}
