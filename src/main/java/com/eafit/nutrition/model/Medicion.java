package com.eafit.nutrition.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

@Entity
@Table(name = "medicion")
public class Medicion {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "fecha", nullable = false)
    private LocalDate fecha;

    @Column(name = "peso", nullable = false)
    private Double peso;      // kg

    @Column(name = "altura", nullable = false)
    private Double altura;    // cm

    @Column(name = "circunferencia_cintura")
    private Double circunferenciaCintura;

    @Column(name = "circunferencia_cadera")
    private Double circunferenciaCadera;

    @Column(name = "porcentaje_grasa_corporal")
    private Double porcentajeGrasaCorporal;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "paciente_id", nullable = false)
    @JsonIgnoreProperties({"notas", "nutricionista"})
    private Paciente paciente;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "nutricionista_id", nullable = false)
    @JsonIgnoreProperties({"pacientes", "notas"})
    private Nutricionista nutricionista;

    public Double calcularIMC() {
        if (altura == null || peso == null || altura <= 0) return null;
        double m = altura / 100.0;
        return peso / (m * m);
    }

    // Propiedades virtuales (6.2)
    @JsonProperty("pacienteInfo")
    public Map<String, Object> getPacienteInfo() {
        if (paciente == null) return null;
        Map<String, Object> info = new HashMap<>();
        info.put("id", paciente.getId());
        info.put("nombre", paciente.getNombre());
        info.put("apellido", paciente.getApellido());
        info.put("email", paciente.getEmail());
        return info;
    }

    @JsonProperty("nutricionistaInfo")
    public Map<String, Object> getNutricionistaInfo() {
        if (nutricionista == null) return null;
        Map<String, Object> info = new HashMap<>();
        info.put("id", nutricionista.getId());
        info.put("nombre", nutricionista.getNombre());
        info.put("apellido", nutricionista.getApellido());
        info.put("numeroLicencia", nutricionista.getNumeroLicencia());
        info.put("especialidad", nutricionista.getEspecialidad());
        return info;
    }

    // Getters/Setters
    public Long getId() { return id; }
    public LocalDate getFecha() { return fecha; }
    public Double getPeso() { return peso; }
    public Double getAltura() { return altura; }
    public Double getCircunferenciaCintura() { return circunferenciaCintura; }
    public Double getCircunferenciaCadera() { return circunferenciaCadera; }
    public Double getPorcentajeGrasaCorporal() { return porcentajeGrasaCorporal; }
    public Paciente getPaciente() { return paciente; }
    public Nutricionista getNutricionista() { return nutricionista; }
    public void setId(Long id) { this.id = id; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
    public void setPeso(Double peso) { this.peso = peso; }
    public void setAltura(Double altura) { this.altura = altura; }
    public void setCircunferenciaCintura(Double v) { this.circunferenciaCintura = v; }
    public void setCircunferenciaCadera(Double v) { this.circunferenciaCadera = v; }
    public void setPorcentajeGrasaCorporal(Double v) { this.porcentajeGrasaCorporal = v; }
    public void setPaciente(Paciente paciente) { this.paciente = paciente; }
    public void setNutricionista(Nutricionista nutricionista) { this.nutricionista = nutricionista; }
}
