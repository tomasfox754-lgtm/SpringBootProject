package com.logitrack.repository;

import com.logitrack.model.*;

import org.springframework.data.jpa.repository.*;

import java.time.LocalDateTime;
import java.util.*;
import com.logitrack.model.TipoMovimiento;
public interface MovimientoRepository extends JpaRepository<Movimiento, Long> {
    long countByTipo(TipoMovimiento tipo);

    List<Movimiento> findByFechaBetweenOrderByFechaDesc(LocalDateTime desde, LocalDateTime hasta);

    List<Movimiento> findAllByOrderByFechaDesc();

    boolean existsByOrigenIdOrDestinoId(Long origenId, Long destinoId);

    List<Movimiento> findTop10ByOrderByFechaDescIdDesc();
}

