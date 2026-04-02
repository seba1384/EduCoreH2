package com.duoc.EduCoreH2.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

@Entity

public class Curso {
    @Id
    @NotNull(message = "El id no puede estar vacio")
    private Integer id;
    @NotBlank(message = "El nombre del estudiante no puede estar vacio")
    private String estudiante;
    @NotBlank(message = "El rut no puede estar vacio")
    private String rut;
    @NotBlank(message = "El curso no puede estar vacio")
    private String curso;
    @NotBlank(message = "El estado del curso no puede estar vacio")
    private String estado;
    private LocalDate fecha;
    @NotBlank(message = "El nivel del curso no puede estar vacio")
    private String nivel;

    public Curso(){

    }

    public Curso(Integer id, String estudiante, String rut, String curso, String estado, LocalDate fecha, String nivel) {
        this.id = id;
        this.estudiante = estudiante;
        this.rut = rut;
        this.curso = curso;
        this.estado = estado;
        this.fecha = fecha;
        this.nivel = nivel;
    }

    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public String getEstudiante() {
        return estudiante;
    }
    public void setEstudiante(String estudiante) {
        this.estudiante = estudiante;
    }
    public String getRut() {
        return rut;
    }
    public void setRut(String rut) {
        this.rut = rut;
    }
    public String getCurso() {
        return curso;
    }
    public void setCurso(String curso) {
        this.curso = curso;
    }
    public String getEstado() {
        return estado;
    }
    public void setEstado(String estado) {
        this.estado = estado;
    }
    public LocalDate getFecha() {
        return fecha;
    }
    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }
    public String getNivel() {
        return nivel;
    }
    public void setNivel(String nivel) {
        this.nivel = nivel;
    }
}




