package com.transacciones.service.entities;

import com.transacciones.service.enums.EstadoTransaccion;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Transaccion {
         @Id
         @GeneratedValue(strategy = GenerationType.IDENTITY)
         private Long id;
         private BigDecimal monto;
         @Enumerated(EnumType.STRING)
         private EstadoTransaccion estado;
         private LocalDateTime fechaCreacion;

         @Version
         private Long version;
}
