package com.transacciones.service.exceptions;

import jakarta.persistence.OptimisticLockException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(EstadoInvalidoException.class)
    public ResponseEntity<ApiException> estadoInvalidoException(EstadoInvalidoException e){
        ApiException exception = ApiException.builder()
                .estado(409)
                .error("Conflict")
                .mensaje(e.getMessage())
                .timestamp(LocalDateTime.now())
                .build();
        return ResponseEntity.status(HttpStatus.CONFLICT).body(exception);
    };
    @ExceptionHandler(ReversionVencidaException.class)
    public ResponseEntity<ApiException> reversionVencidaException(ReversionVencidaException e){
        ApiException exception = ApiException.builder()
                .estado(422)
                .error("Unprocessable Entity")
                .mensaje(e.getMessage())
                .timestamp(LocalDateTime.now())
                .build();
        return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY).body(exception);
    };
    //Excepción que se dispara al existir un error de concurrencia al ser evaluada la consulta en el save
    @ExceptionHandler(OptimisticLockException.class)
    public ResponseEntity<ApiException> optimisticLockException(OptimisticLockException e){
        ApiException exception = ApiException.builder()
                .estado(409)
                .error("Conflit")
                .mensaje("La transacción tiene problemas de concurrencia")
                .timestamp(LocalDateTime.now())
                .build();
        return ResponseEntity.status(HttpStatus.CONFLICT).body(exception);
    };

}
