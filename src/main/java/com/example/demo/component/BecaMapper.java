package com.example.demo.component;

import com.example.demo.dto.BecaRequestDTO;
import com.example.demo.dto.BecaResponseDTO;
import com.example.demo.model.Beca;
import org.springframework.stereotype.Component;

@Component
public class BecaMapper {

    public Beca toEntity(BecaRequestDTO dto) {
        Beca beca = new Beca();
        beca.setCodigoBeca(dto.getCodigoBeca().trim());
        beca.setNombreBeca(dto.getNombreBeca().trim());
        beca.setBeneficiario(dto.getBeneficiario().trim());
        beca.setMontoMensual(dto.getMontoMensual());
        beca.setPromedioMinimo(dto.getPromedioMinimo());
        beca.setDuracionMeses(dto.getDuracionMeses());
        beca.setFechaInicio(dto.getFechaInicio());
        beca.setEstado(dto.getEstado().trim().toUpperCase());
        return beca;
    }

    public void updateEntity(Beca beca, BecaRequestDTO dto) {
        beca.setCodigoBeca(dto.getCodigoBeca().trim());
        beca.setNombreBeca(dto.getNombreBeca().trim());
        beca.setBeneficiario(dto.getBeneficiario().trim());
        beca.setMontoMensual(dto.getMontoMensual());
        beca.setPromedioMinimo(dto.getPromedioMinimo());
        beca.setDuracionMeses(dto.getDuracionMeses());
        beca.setFechaInicio(dto.getFechaInicio());
        beca.setEstado(dto.getEstado().trim().toUpperCase());
    }

    public BecaResponseDTO toResponseDTO(Beca beca) {
        return new BecaResponseDTO(
                beca.getId(),
                beca.getCodigoBeca(),
                beca.getNombreBeca(),
                beca.getBeneficiario(),
                beca.getMontoMensual(),
                beca.getPromedioMinimo(),
                beca.getDuracionMeses(),
                beca.getFechaInicio(),
                beca.getEstado()
        );
    }
}
