package com.semana3java.sistemaencuestasbackend.Services;

import com.semana3java.sistemaencuestasbackend.models.Preguntamodel;

import java.util.List;
import java.util.Optional;

public interface PreguntaServices {

    Preguntamodel agregarPreguntaAEncuesta(Long encuestaId, String contenido);

    List<Preguntamodel>obtenerPreguntasPorEncuesta(Long encuestaId);

    Optional<Preguntamodel> obtenerDetallesPregunta(Long preguntaId);

    Preguntamodel actualizarPregunta(Long preguntaId, String nuevoContenido, Long encuestaId);

    void eliminarPregunta(Long preguntaId);

}
