package com.semana3java.sistemaencuestasbackend.Repository;

import com.semana3java.sistemaencuestasbackend.models.Preguntamodel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PreguntaRepository extends JpaRepository<Preguntamodel, Long> {

    List<Preguntamodel> findByEncuestaId(Long encuestaId);

}
