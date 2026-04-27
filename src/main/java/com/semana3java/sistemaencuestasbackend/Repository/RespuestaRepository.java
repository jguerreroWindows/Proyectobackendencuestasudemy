package com.semana3java.sistemaencuestasbackend.Repository;

import com.semana3java.sistemaencuestasbackend.models.Respuestamodel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RespuestaRepository extends JpaRepository<Respuestamodel,Long> {

    List<Respuestamodel> findByPreguntaId(Long preguntaId);

}
