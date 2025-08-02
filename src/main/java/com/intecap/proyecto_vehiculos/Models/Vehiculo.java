package com.intecap.proyecto_vehiculos.Models;


import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name="vehiculo")
public class Vehiculo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private long id;
    private String placa;
    private String marca;
    private String color;
    private String tipo;
    private String modelo;

    @Column(name = "fecha_registro")
    private String fechaRegistro;

    @OneToMany(mappedBy = "vehiculo", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<RegistroIngreso> ingresos;


    public Vehiculo() {
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(String fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public List<RegistroIngreso> getIngresos() {
        return ingresos;
    }

    public void setIngresos(List<RegistroIngreso> ingresos) {
        this.ingresos = ingresos;
    }
}
