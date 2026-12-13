package com.example.demo.dto;

import java.time.LocalDate;

public class BecaResponseDTO {

    private Long id;
    private String codigoBeca;
    private String nombreBeca;
    private String beneficiario;
    private Double montoMensual;
    private Double promedioMinimo;
    private Integer duracionMeses;
    private LocalDate fechaInicio;
    private String estado;

    public BecaResponseDTO() {
    }

    public BecaResponseDTO(Long id, String codigoBeca, String nombreBeca, String beneficiario,
                           Double montoMensual, Double promedioMinimo, Integer duracionMeses,
                           LocalDate fechaInicio, String estado) {
        this.id = id;
        this.codigoBeca = codigoBeca;
        this.nombreBeca = nombreBeca;
        this.beneficiario = beneficiario;
        this.montoMensual = montoMensual;
        this.promedioMinimo = promedioMinimo;
        this.duracionMeses = duracionMeses;
        this.fechaInicio = fechaInicio;
        this.estado = estado;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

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