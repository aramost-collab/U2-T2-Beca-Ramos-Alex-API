package com.example.demo.controller;

import com.example.demo.dto.BecaRequestDTO;
import com.example.demo.dto.BecaResponseDTO;
import com.example.demo.service.BecaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/becas")
public class BecaController {

    private final BecaService becaService;

    public BecaController(BecaService becaService) {
        this.becaService = becaService;
    }

    @GetMapping
    public ResponseEntity<List<BecaResponseDTO>> listarTodas() {
        return ResponseEntity.ok(becaService.listarTodas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BecaResponseDTO> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(becaService.obtenerPorId(id));
    }

    @PostMapping
    public ResponseEntity<BecaResponseDTO> crear(@Valid @RequestBody BecaRequestDTO dto) {
        BecaResponseDTO creada = becaService.crear(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(creada);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BecaResponseDTO> actualizarCompleto(
            @PathVariable Long id,
            @Valid @RequestBody BecaRequestDTO dto) {

        return ResponseEntity.ok(
                becaService.actualizarCompleto(id, dto)
        );
    }

    @PatchMapping("/{id}")
    public ResponseEntity<BecaResponseDTO> actualizarParcial(
            @PathVariable Long id,
            @RequestBody Map<String, Object> cambios) {

        return ResponseEntity.ok(
                becaService.actualizarParcial(id, cambios)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        becaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/activos")
    public ResponseEntity<List<BecaResponseDTO>> listarActivas() {
        return ResponseEntity.ok(
                becaService.listarActivas()
        );
    }

    @GetMapping("/total")
    public ResponseEntity<Map<String, Long>> contarTotal() {
        return ResponseEntity.ok(
                Map.of("total", becaService.contarTotal())
        );
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<BecaResponseDTO>> buscarPorBeneficiario(
            @RequestParam String beneficiario) {

        return ResponseEntity.ok(
                becaService.buscarPorBeneficiario(beneficiario)
        );
    }

    @GetMapping("/filtrar")
    public ResponseEntity<List<BecaResponseDTO>> filtrar(
            @RequestParam(required = false) String estado,
            @RequestParam(required = false) Double montoMinimo) {

        return ResponseEntity.ok(
                becaService.filtrar(estado, montoMinimo)
        );
    }
}