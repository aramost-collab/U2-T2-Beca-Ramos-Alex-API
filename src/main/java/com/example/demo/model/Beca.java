package com.example.demo.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

@Entity
@Table(name = "becas")
public class Beca {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Atributo único
    @Column(name = "codigo_beca", unique = true, nullable = false, length = 20)
    @NotBlank(message = "El código de beca es obligatorio")
    @Size(max = 20, message = "El código de beca no puede superar 20 caracteres")
    private String codigoBeca;

    // Atributo 1: String
    @Column(name = "nombre_beca", nullable = false, length = 100)
    @NotBlank(message = "El nombre de la beca es obligatorio")
    private String nombreBeca;

    // Atributo 2: String
    @Column(name = "beneficiario", nullable = false, length = 100)
    @NotBlank(message = "El nombre del beneficiario es obligatorio")
    private String beneficiario;

    // Atributo 3: Double
    @Column(name = "monto_mensual", nullable = false)
    @NotNull(message = "El monto mensual es obligatorio")
    @Positive(message = "El monto mensual debe ser mayor que 0")
    private Double montoMensual;

    // Atributo 4: Double
    @Column(name = "promedio_minimo", nullable = false)
    @NotNull(message = "El promedio mínimo es obligatorio")
    @DecimalMin(value = "0.0", message = "El promedio mínimo no puede ser negativo")
    @DecimalMax(value = "10.0", message = "El promedio mínimo no puede superar 10.0")
    private Double promedioMinimo;

    // Atributo 5: Integer
    @Column(name = "duracion_meses", nullable = false)
    @NotNull(message = "La duración en meses es obligatoria")
    @Min(value = 1, message = "La duración debe ser de al menos 1 mes")
    @Max(value = 60, message = "La duración no puede superar 60 meses")
    private Integer duracionMeses;

    // Atributo 6: LocalDate
    @Column(name = "fecha_inicio", nullable = false)
    @NotNull(message = "La fecha de inicio es obligatoria")
    private LocalDate fechaInicio;

    // Campo de estado
    @Column(name = "estado", nullable = false, length = 20)
    @NotBlank(message = "El estado es obligatorio")
    private String estado; // ACTIVA, SUSPENDIDA, FINALIZADA

    public Beca() {
    }

    public Beca(Long id, String codigoBeca, String nombreBeca, String beneficiario,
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