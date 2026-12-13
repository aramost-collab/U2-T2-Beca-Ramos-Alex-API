package com.example.demo.repository;

import com.example.demo.model.Beca;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BecaRepository extends JpaRepository<Beca, Long> {

    boolean existsByCodigoBecaIgnoreCase(String codigoBeca);

    boolean existsByCodigoBecaIgnoreCaseAndIdNot(String codigoBeca, Long id);

    List<Beca> findByEstadoIgnoreCase(String estado);

    List<Beca> findByBeneficiarioContainingIgnoreCase(String beneficiario);

    List<Beca> findByMontoMensualGreaterThanEqual(Double montoMinimo);
}
