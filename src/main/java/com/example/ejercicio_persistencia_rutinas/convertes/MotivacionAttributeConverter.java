package com.example.ejercicio_persistencia_rutinas.convertes;

import com.example.ejercicio_persistencia_rutinas.models.entities.motivaciones.BajarDePeso;
import com.example.ejercicio_persistencia_rutinas.models.entities.motivaciones.Mantener;
import com.example.ejercicio_persistencia_rutinas.models.entities.motivaciones.Motivacion;
import com.example.ejercicio_persistencia_rutinas.models.entities.motivaciones.Tonificar;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class MotivacionAttributeConverter implements AttributeConverter<Motivacion, String> {

    @Override
    public String convertToDatabaseColumn(Motivacion motivacion) {
        if (motivacion == null) {
            return null;
        }
        String motivacionString = "";

        if (motivacion instanceof BajarDePeso) {
            motivacionString = "BAJAR_DE_PESO";
        } else if (motivacion instanceof Mantener) {
            motivacionString = "MANTENER";
        } else if (motivacion instanceof Tonificar) {
            motivacionString = "TONIFICAR";
        }
        return motivacionString;
    }

    @Override
    public Motivacion convertToEntityAttribute(String m) {
        return switch (m) {
            case "BAJAR_DE_PESO" -> new BajarDePeso();
            case "MANTENER" -> new Mantener();
            case "TONIFICAR" -> new Tonificar();
            default -> null;
        };
    }
}
