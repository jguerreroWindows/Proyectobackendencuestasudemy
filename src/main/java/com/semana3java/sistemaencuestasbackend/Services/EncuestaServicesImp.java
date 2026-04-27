package com.semana3java.sistemaencuestasbackend.Services;

import com.semana3java.sistemaencuestasbackend.Repository.EncuestaRepository;
import com.semana3java.sistemaencuestasbackend.models.Encuestamodel;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class EncuestaServicesImp implements EncuestaServices{

    @Autowired
    private EncuestaRepository encuestaRepository;

    @Override
    public Encuestamodel CrearEncuesta(String titulo) {
        Encuestamodel encuesta= new Encuestamodel();
        encuesta.setTitulo(titulo);
        return encuestaRepository.save(encuesta);
    }

    @Override
    public List<Encuestamodel> obtenerTodasLasEncuestas() {
        return encuestaRepository.findAll();
    }

    @Override
    public Optional<Encuestamodel> obtenerDetallesEncuesta(Long encuestaId) {
        return encuestaRepository.findById(encuestaId);
    }


    @Override
    public Encuestamodel actualizarEncuesta(Long encuestaId, String nuevoTitulo) {
        return encuestaRepository.findById(encuestaId).map(encuestamodel -> {
            encuestamodel.setTitulo(nuevoTitulo);
            return encuestaRepository.save(encuestamodel);
        }).orElse(null);
    }

    @Override
    public void eliminarEncuesta(Long encuestaId) {
        encuestaRepository.deleteById(encuestaId);

    }
}
