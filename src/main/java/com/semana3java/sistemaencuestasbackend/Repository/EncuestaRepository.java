package com.semana3java.sistemaencuestasbackend.Repository;

import com.semana3java.sistemaencuestasbackend.models.Encuestamodel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EncuestaRepository extends JpaRepository<Encuestamodel, Long> {


}
