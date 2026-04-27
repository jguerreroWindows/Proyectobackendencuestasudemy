package com.semana3java.sistemaencuestasbackend.Services;

import com.semana3java.sistemaencuestasbackend.Repository.EncuestaRepository;
import com.semana3java.sistemaencuestasbackend.Repository.PreguntaRepository;
import com.semana3java.sistemaencuestasbackend.models.Encuestamodel;
import com.semana3java.sistemaencuestasbackend.models.Preguntamodel;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class PreguntaServicesImp implements PreguntaServices {

    @Autowired
    private PreguntaRepository preguntaRepository;

    @Autowired
    private EncuestaRepository encuestaRepository;


    @Override
    public Preguntamodel agregarPreguntaAEncuesta(Long encuestaId, String contenido) {
        Optional<Encuestamodel>optionalEncuesta= encuestaRepository.findById(encuestaId);
        return optionalEncuesta.map(encuestamodel -> {
            Preguntamodel pregunta = new Preguntamodel(null, contenido,encuestamodel,new ArrayList<>());
            encuestamodel.getPreguntas().add(pregunta);

            encuestaRepository.save(encuestamodel);
            return pregunta;
        }).orElse(null);
    }

    @Override
    public List<Preguntamodel> obtenerPreguntasPorEncuesta(Long encuestaId) {
        return preguntaRepository.findByEncuestaId(encuestaId);
    }

    @Override
    public Optional<Preguntamodel> obtenerDetallesPregunta(Long preguntaId) {
        return preguntaRepository.findById(preguntaId);
    }

    @Override
    public Preguntamodel actualizarPregunta(Long preguntaId, String nuevoContenido, Long encuestaId) {
        return preguntaRepository.findById(preguntaId).map(preguntamodel -> {
            preguntamodel.setContenido(nuevoContenido);
            Optional<Encuestamodel>optionalEncuesta=encuestaRepository.findById(encuestaId);
            optionalEncuesta.ifPresent(preguntamodel::setEncuesta);
            return preguntaRepository.save(preguntamodel);
        }).orElse(null);
    }

    @Override
    public void eliminarPregunta(Long preguntaId) {

        preguntaRepository.findById(preguntaId).ifPresent(preguntamodel -> {
            Encuestamodel encuesta = preguntamodel.getEncuesta();
            encuesta.getPreguntas().remove(preguntamodel);

            preguntaRepository.deleteById(preguntaId);
            encuestaRepository.save(encuesta);
        });
    }
}
