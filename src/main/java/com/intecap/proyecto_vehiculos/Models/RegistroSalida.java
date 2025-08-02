package com.intecap.proyecto_vehiculos.Models;


import jakarta.persistence.*;

@Entity
@Table(name = "registro_salida")
public class RegistroSalida {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn (name = "ingreso_id")

    private RegistroIngreso ingreso;

    @Column(name="fecha_salida")
    private String fechaSalida;

    public RegistroSalida() {
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public RegistroIngreso getIngreso() {
        return ingreso;
    }

    public void setIngreso(RegistroIngreso ingreso) {
        this.ingreso = ingreso;
    }

    public String getFechaSalida() {
        return fechaSalida;
    }

    public void setFechaSalida(String fechaSalida) {
        this.fechaSalida = fechaSalida;
    }
}
