package com.example.ejercicio_persistencia_rutinas.models.entities;

import com.example.ejercicio_persistencia_rutinas.convertes.MotivacionAttributeConverter;
import com.example.ejercicio_persistencia_rutinas.models.entities.motivaciones.Motivacion;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "deportista")
// Se decide persistir la clase Deportista, ya que es la entidad principal del sistema
public class Deportista {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nombre")
    private String nombre;

    @Column(name = "apellido")
    private String apellido;

    // No es una entidad por lo tanto se usa ElementCollection
    @ElementCollection
    @CollectionTable(name = "contactos", joinColumns = @JoinColumn(name = "deportista_id"))
    @Column(name = "contacto")
    private List<String> contactos;

    // Como es una interfaz de la que implementan clases statless, se decidió usar un converter para guardar el tipo de motivación
    @Convert(converter = MotivacionAttributeConverter.class)
    private Motivacion motivacionPrincipal;

    @Column(name = "peso_inicial_kilos")
    private Double pesoInicialEnKilos;

    public Deportista() {
        this.contactos = new ArrayList<>();
    }

    public void agregarContacto(String contacto) {
        contactos.add(contacto);
    }

}
