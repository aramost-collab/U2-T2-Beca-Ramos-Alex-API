package com.example.demo.service;

import com.example.demo.component.BecaMapper;
import com.example.demo.dto.BecaRequestDTO;
import com.example.demo.dto.BecaResponseDTO;
import com.example.demo.error.BecaNotFoundException;
import com.example.demo.error.DuplicateCodigoBecaException;
import com.example.demo.model.Beca;
import com.example.demo.repository.BecaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Set;

@Service
public class BecaService {

    private static final Set<String> ESTADOS_VALIDOS = Set.of("ACTIVA", "SUSPENDIDA", "FINALIZADA");

    private final BecaRepository becaRepository;
    private final BecaMapper becaMapper;

    public BecaService(BecaRepository becaRepository, BecaMapper becaMapper) {
        this.becaRepository = becaRepository;
        this.becaMapper = becaMapper;
    }

    public List<BecaResponseDTO> listarTodas() {
        return becaRepository.findAll().stream()
                .map(becaMapper::toResponseDTO)
                .toList();
    }

    public BecaResponseDTO obtenerPorId(Long id) {
        Beca beca = buscarEntidadPorId(id);
        return becaMapper.toResponseDTO(beca);
    }

    public BecaResponseDTO crear(BecaRequestDTO dto) {
        String codigoNormalizado = dto.getCodigoBeca().trim();
        if (becaRepository.existsByCodigoBecaIgnoreCase(codigoNormalizado)) {
            throw new DuplicateCodigoBecaException("Ya existe una beca con el código: " + codigoNormalizado);
        }
        validarEstado(dto.getEstado());

        Beca nueva = becaMapper.toEntity(dto);
        Beca guardada = becaRepository.save(nueva);
        return becaMapper.toResponseDTO(guardada);
    }

    public BecaResponseDTO actualizarCompleto(Long id, BecaRequestDTO dto) {
        Beca existente = buscarEntidadPorId(id);
        String codigoNormalizado = dto.getCodigoBeca().trim();

        if (becaRepository.existsByCodigoBecaIgnoreCaseAndIdNot(codigoNormalizado, id)) {
            throw new DuplicateCodigoBecaException("Ya existe otra beca con el código: " + codigoNormalizado);
        }
        validarEstado(dto.getEstado());

        becaMapper.updateEntity(existente, dto);
        Beca actualizada = becaRepository.save(existente);
        return becaMapper.toResponseDTO(actualizada);
    }

    public BecaResponseDTO actualizarParcial(Long id, Map<String, Object> cambios) {
        Beca existente = buscarEntidadPorId(id);

        if (cambios == null || cambios.isEmpty()) {
            throw new IllegalArgumentException("El cuerpo de PATCH no puede estar vacío");
        }

        if (cambios.containsKey("codigoBeca")) {
            String nuevoCodigo = String.valueOf(cambios.get("codigoBeca")).trim();
            if (nuevoCodigo.isBlank()) {
                throw new IllegalArgumentException("codigoBeca no puede estar vacío");
            }
            if (becaRepository.existsByCodigoBecaIgnoreCaseAndIdNot(nuevoCodigo, id)) {
                throw new DuplicateCodigoBecaException("Ya existe otra beca con el código: " + nuevoCodigo);
            }
            existente.setCodigoBeca(nuevoCodigo);
        }

        if (cambios.containsKey("nombreBeca")) {
            String nombre = String.valueOf(cambios.get("nombreBeca")).trim();
            if (nombre.isBlank()) {
                throw new IllegalArgumentException("nombreBeca no puede estar vacío");
            }
            existente.setNombreBeca(nombre);
        }

        if (cambios.containsKey("beneficiario")) {
            String beneficiario = String.valueOf(cambios.get("beneficiario")).trim();
            if (beneficiario.isBlank()) {
                throw new IllegalArgumentException("beneficiario no puede estar vacío");
            }
            existente.setBeneficiario(beneficiario);
        }

        if (cambios.containsKey("montoMensual")) {
            Double monto = convertirADouble(cambios.get("montoMensual"), "montoMensual");
            if (monto <= 0) {
                throw new IllegalArgumentException("montoMensual debe ser mayor que 0");
            }
            existente.setMontoMensual(monto);
        }

        if (cambios.containsKey("promedioMinimo")) {
            Double promedio = convertirADouble(cambios.get("promedioMinimo"), "promedioMinimo");
            if (promedio < 0.0 || promedio > 10.0) {
                throw new IllegalArgumentException("promedioMinimo debe estar entre 0.0 y 10.0");
            }
            existente.setPromedioMinimo(promedio);
        }

        if (cambios.containsKey("duracionMeses")) {
            Integer duracion = convertirAInteger(cambios.get("duracionMeses"), "duracionMeses");
            if (duracion < 1 || duracion > 60) {
                throw new IllegalArgumentException("duracionMeses debe estar entre 1 y 60");
            }
            existente.setDuracionMeses(duracion);
        }

        if (cambios.containsKey("estado")) {
            String estado = String.valueOf(cambios.get("estado")).trim().toUpperCase();
            validarEstado(estado);
            existente.setEstado(estado);
        }

        Beca guardada = becaRepository.save(existente);
        return becaMapper.toResponseDTO(guardada);
    }

    public void eliminar(Long id) {
        Beca existente = buscarEntidadPorId(id);
        becaRepository.delete(existente);
    }

    public List<BecaResponseDTO> listarActivas() {
        return becaRepository.findByEstadoIgnoreCase("ACTIVA").stream()
                .map(becaMapper::toResponseDTO)
                .toList();
    }

    public long contarTotal() {
        return becaRepository.count();
    }

    public List<BecaResponseDTO> buscarPorBeneficiario(String beneficiario) {
        return becaRepository.findByBeneficiarioContainingIgnoreCase(beneficiario.trim()).stream()
                .map(becaMapper::toResponseDTO)
                .toList();
    }

    public List<BecaResponseDTO> filtrar(String estado, Double montoMinimo) {
        List<Beca> base = (estado != null && !estado.isBlank())
                ? becaRepository.findByEstadoIgnoreCase(estado.trim())
                : becaRepository.findAll();

        return base.stream()
                .filter(b -> montoMinimo == null || b.getMontoMensual() >= montoMinimo)
                .map(becaMapper::toResponseDTO)
                .toList();
    }

    private Beca buscarEntidadPorId(Long id) {
        return becaRepository.findById(id)
                .orElseThrow(() -> new BecaNotFoundException("No se encontró la beca con ID: " + id));
    }

    private void validarEstado(String estado) {
        if (estado == null || !ESTADOS_VALIDOS.contains(estado.trim().toUpperCase())) {
            throw new IllegalArgumentException("Estado inválido. Valores permitidos: ACTIVA, SUSPENDIDA, FINALIZADA");
        }
    }

    private Double convertirADouble(Object valor, String campo) {
        if (valor instanceof Number num) {
            return num.doubleValue();
        }
        try {
            return Double.parseDouble(String.valueOf(valor));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Valor numérico inválido para " + campo);
        }
    }

    private Integer convertirAInteger(Object valor, String campo) {
        if (valor instanceof Number num) {
            return num.intValue();
        }
        try {
            return Integer.parseInt(String.valueOf(valor));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Valor entero inválido para " + campo);
        }
    }
}