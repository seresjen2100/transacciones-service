package com.transacciones.service.services;

import com.transacciones.service.entities.Transaccion;
import com.transacciones.service.enums.EstadoTransaccion;
import com.transacciones.service.exceptions.EstadoInvalidoException;
import com.transacciones.service.exceptions.ReversionVencidaException;
import com.transacciones.service.repositories.TransaccionRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class TransaccionService {

    private final TransaccionRepository transaccionRepository;

    public TransaccionService(TransaccionRepository transaccionRepository) {
        this.transaccionRepository = transaccionRepository;
    }

    @Transactional
    public void reversar(Long id) {
        Transaccion t = transaccionRepository.findById(id).orElseThrow(()->new
                RuntimeException("Transaccion no encontrada " + id));

        //Primero evaluamos que la transacción esté aprobada para ser reversada, sino debe retornar una excepción
        if(t.getEstado() != EstadoTransaccion.APROBADA){
            throw new EstadoInvalidoException("La transacción “ + id + ” no se puede reversar ya que su estado es" +
                    t.getEstado());
        }
        //Se evalua que la transacción se encuentre dentro del tiempo permitido para poder ser reversada
        if (LocalDateTime.now().isAfter(t.getFechaCreacion().plusHours(24))){
            throw new ReversionVencidaException("La transacción “ + id + ” no se puede reversar porque su tiempo permitido ya vencio");
        }
        t.setEstado(EstadoTransaccion.REVERSADA);

        //2.- La concurrencia la evaluamos inmediatamente con el @Version dentro del saveAndFlush disparando la
        //excepción OptimistLockException retornando al usuario la configurada dentro de las
        //GlobalExceptionsHandler
        transaccionRepository.saveAndFlush(t);
        //auditoriaService.registrarReversion(id);
    }
}
