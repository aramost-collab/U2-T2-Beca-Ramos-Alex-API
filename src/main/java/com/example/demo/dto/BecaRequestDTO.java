package com.example.demo.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

public class BecaRequestDTO {

    @NotBlank(message = "El código de beca es obligatorio")
    @Size(max = 20, message = "El código de beca no puede superar 20 caracteres")
    private String codigoBeca;

    @NotBlank(message = "El nombre de la beca es obligatorio")
    private String nombreBeca;

    @NotBlank(message = "El nombre del beneficiario es obligatorio")
    private String beneficiario;

    @NotNull(message = "El monto mensual es obligatorio")
    @Positive(message = "El monto mensual debe ser mayor que 0")
    private Double montoMensual;

    @NotNull(message = "El promedio mínimo es obligatorio")
    @DecimalMin(value = "0.0", message = "El promedio mínimo no puede ser negativo")
    @DecimalMax(value = "10.0", message = "El promedio mínimo no puede superar 10.0")
    private Double promedioMinimo;

    @NotNull(message = "La duración en meses es obligatoria")
    @Min(value = 1, message = "La duración debe ser de al menos 1 mes")
    @Max(value = 60, message = "La duración no puede superar 60 meses")
    private Integer duracionMeses;

    @NotNull(message = "La fecha de inicio es obligatoria")
    private LocalDate fechaInicio;

    @NotBlank(message = "El estado es obligatorio")
    private String estado;

    public String getCodigoBeca() { return codigoBeca; }
    public void setCodigoBeca(String codigoBeca) { this.codigoBeca = codigoBeca; }

    public String getNombreBeca() { return nombreBeca; }
    public void setNombreBeca(String nombreBeca) { this.nombreBeca = nombreBeca; }

    public String getBeneficiario() { return beneficiario; }
    public void setBeneficiario(String beneficiario) { this.beneficiario = beneficiario; }

    public Double getMontoMensual() { return montoMensual; }
    public void setMontoMensual(Double montoMensual) { this.montoMensual = montoMensual; }

    public Double getPromedioMinimo() { return promedioMinimo; }
    public void setPromedioMinimo(Double promedioMinimo) { this.promedioMinimo = promedioMinimo; }

    public Integer getDuracionMeses() { return duracionMeses; }
    public void setDuracionMeses(Integer duracionMeses) { this.duracionMeses = duracionMeses; }

    public LocalDate getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(LocalDate fechaInicio) { this.fechaInicio = fechaInicio; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}
