package com.example.ejercicio_persistencia_rutinas.models.entities.motivaciones;

import com.example.ejercicio_persistencia_rutinas.models.entities.Deportista;
import com.example.ejercicio_persistencia_rutinas.models.entities.Rutina;


public interface Motivacion {
    Rutina generarRutinaPara(Deportista deportista);
}
