package com.semana3java.sistemaencuestasbackend.Services;

import com.semana3java.sistemaencuestasbackend.models.Encuestamodel;

import java.util.List;
import java.util.Optional;

public interface EncuestaServices {

    Encuestamodel CrearEncuesta (String titulo);

    List<Encuestamodel> obtenerTodasLasEncuestas();

    Optional<Encuestamodel>obtenerDetallesEncuesta(Long encuestaId);

    Encuestamodel actualizarEncuesta(Long encuestaId, String nuevoTitulo);

    void eliminarEncuesta(Long encuestaId);

}
