package com.semana3java.sistemaencuestasbackend.Services;

import com.semana3java.sistemaencuestasbackend.Repository.PreguntaRepository;
import com.semana3java.sistemaencuestasbackend.Repository.RespuestaRepository;
import com.semana3java.sistemaencuestasbackend.models.Preguntamodel;
import com.semana3java.sistemaencuestasbackend.models.Respuestamodel;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class RespuestaServicesImp implements RespuestaServices{

    @Autowired
    private RespuestaRepository respuestaRepository;

    @Autowired
    private PreguntaRepository preguntaRepository;

    @Override
    public Respuestamodel agregarRespuestaAPreggunta(Long preguntaId, String contenido) {
        Optional<Preguntamodel>preguntaOptional = preguntaRepository.findById(preguntaId);
        return preguntaOptional.map(preguntamodel -> {
            Respuestamodel respuesta = new Respuestamodel(null,contenido,preguntamodel);
            preguntamodel.getRespuestas().add(respuesta);

            preguntaRepository.save(preguntamodel);
            return respuesta;
        }).orElse(null);
    }

    @Override
    public List<Respuestamodel> obtenerRespuestaporPregunta(Long preguntaId) {
        return respuestaRepository.findByPreguntaId(preguntaId);
    }

    @Override
    public Optional<Respuestamodel> obtenerDetallesRespuesta(Long respuestaId) {
        return respuestaRepository.findById(respuestaId);
    }

    @Override
    public Respuestamodel actualizarRespuesta(Long respuestaId, String nuevoContenido) {
        return respuestaRepository.findById(respuestaId).map(respuestamodel -> {respuestamodel.setContenido(nuevoContenido);
                    return respuestaRepository.save(respuestamodel);
                }).orElse(null);
    }

    @Override
    public void eliminarRespuesta(Long respuestaId) {

        respuestaRepository.findById(respuestaId).ifPresent(respuestamodel -> {
            Preguntamodel pregunta = respuestamodel.getPregunta();
            pregunta.getRespuestas().remove(respuestamodel);
        });
    }
}
