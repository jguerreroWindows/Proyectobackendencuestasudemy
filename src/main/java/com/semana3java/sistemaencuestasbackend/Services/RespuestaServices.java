package com.semana3java.sistemaencuestasbackend.Services;

import com.semana3java.sistemaencuestasbackend.models.Respuestamodel;

import java.util.List;
import java.util.Optional;

public interface RespuestaServices {

    Respuestamodel agregarRespuestaAPreggunta(Long preguntaId, String contenido);

    List<Respuestamodel>obtenerRespuestaporPregunta(Long preguntaId);

    Optional<Respuestamodel>obtenerDetallesRespuesta(Long respuestaId);

    Respuestamodel actualizarRespuesta(Long respuestaId, String nuevoContenido);

    void eliminarRespuesta(Long respuestaId);
}
