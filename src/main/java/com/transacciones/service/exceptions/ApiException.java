package com.transacciones.service.exceptions;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Setter
@Getter
@Builder
@AllArgsConstructor
public class ApiException{
    private int estado;
    private String error;
    private String mensaje;
    private String code;
    private LocalDateTime timestamp;
}
