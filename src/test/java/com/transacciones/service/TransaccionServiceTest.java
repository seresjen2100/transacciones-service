package com.transacciones.service;

import com.transacciones.service.entities.Transaccion;
import com.transacciones.service.enums.EstadoTransaccion;
import com.transacciones.service.exceptions.ReversionVencidaException;
import com.transacciones.service.repositories.TransaccionRepository;
import com.transacciones.service.services.TransaccionService;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;

import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class TransaccionServiceTest {

    @Mock
    private TransaccionRepository transaccionRepository;
    @InjectMocks
    private TransaccionService transaccionService;
    @Test
    void test_reversionRechazadaPorTiempo24(){
        Transaccion t = new Transaccion();
        t.setEstado(EstadoTransaccion.APROBADA);
        t.setFechaCreacion(LocalDateTime.now().minusHours(25));
        when(transaccionRepository.findById(1L)).thenReturn(Optional.of(t));
        assertThrows(ReversionVencidaException.class, ()-> transaccionService.reversar(1L) );
    }

}
