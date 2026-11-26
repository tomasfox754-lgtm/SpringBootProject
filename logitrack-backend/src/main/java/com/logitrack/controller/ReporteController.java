package com.logitrack.controller;
import com.logitrack.model.TipoMovimiento;
import com.logitrack.repository.MovimientoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;

@RestController
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
public class ReporteController {

    private final MovimientoRepository repo;
    @GetMapping("/reportes/movimientos")
    public Map<String, Long> reporte() {
        return Map.of(
                "totalMovimientos", repo.count(),
                "entradas", repo.countByTipo(TipoMovimiento.ENTRADA),
                "salidas", repo.countByTipo(TipoMovimiento.SALIDA),
                "transferencias", repo.countByTipo(TipoMovimiento.TRANSFERENCIA)

        );

      }

    }

