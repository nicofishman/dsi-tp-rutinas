package com.example.ejercicio_persistencia_rutinas.models.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "dia_de_entrenamiento")
// Se debe persistir pues: Es necesario que cada rutina sepa cuál fue su anterior, y que cada día de entrenamiento sepa cuál es el siguiente. Hay que guardar la informacion
public class DiaDeEntrenamiento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Pues un dia tiene distintos entrenamietos y se pueden repetir en distintos dias
    @ManyToMany()
    @JoinTable(
            name = "dia_ejercicio",
            joinColumns = @JoinColumn(name = "dia_id"),
            inverseJoinColumns = @JoinColumn(name = "ejercicio_id")
    )
    private List<Ejercicio> ejercicios;

    @Column(name = "numero")
    private Integer numero; // representa el orden en la duracion de la rutina.

    // Porque solo existe un siguiente dia por logica
    @OneToOne
    @JoinColumn(name = "siguiente_dia_id")
    private DiaDeEntrenamiento siguienteDia;

    public DiaDeEntrenamiento() {
        this.ejercicios = new ArrayList<>();
    }

    public void agregarEjercicio(Ejercicio ejercicio) {
        this.ejercicios.add(ejercicio);
    }
}
