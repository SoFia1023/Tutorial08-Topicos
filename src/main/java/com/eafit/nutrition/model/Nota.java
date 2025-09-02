package com.eafit.nutrition.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "nota")
public class Nota {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "titulo", nullable = false, length = 255)
    private String titulo;

    @Column(name = "contenido", nullable = false, columnDefinition = "TEXT")
    private String contenido;

    @Column(name = "fecha_creacion", nullable = false)
    private LocalDateTime fechaCreacion;

    @Column(name = "tipo_nota", length = 50)
    private String tipoNota;

    // EAGER con Paciente 
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "paciente_id", nullable = false)
    @JsonIgnoreProperties({"notas", "nutricionista"})
    private Paciente paciente;

    // LAZY con Nutricionista
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "nutricionista_id", nullable = false)
    @JsonIgnoreProperties({"pacientes", "notas"})
    private Nutricionista nutricionista;

    public Nota() {}

    // Getters/Setters
    public Long getId() { return id; }
    public String getTitulo() { return titulo; }
    public String getContenido() { return contenido; }
    public LocalDateTime getFechaCreacion() { return fechaCreacion; }
    public String getTipoNota() { return tipoNota; }
    public Paciente getPaciente() { return paciente; }
    public Nutricionista getNutricionista() { return nutricionista; }
    public void setId(Long id) { this.id = id; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public void setContenido(String contenido) { this.contenido = contenido; }
    public void setFechaCreacion(LocalDateTime fechaCreacion) { this.fechaCreacion = fechaCreacion; }
    public void setTipoNota(String tipoNota) { this.tipoNota = tipoNota; }
    public void setPaciente(Paciente paciente) { this.paciente = paciente; }
    public void setNutricionista(Nutricionista nutricionista) { this.nutricionista = nutricionista; }
}
