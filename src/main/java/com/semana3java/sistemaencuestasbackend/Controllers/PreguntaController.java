package com.semana3java.sistemaencuestasbackend.Controllers;

import com.semana3java.sistemaencuestasbackend.Services.PreguntaServices;
import com.semana3java.sistemaencuestasbackend.models.Preguntamodel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;

@CrossOrigin("*")
@RestController
@RequestMapping("/api/preguntas")
public class PreguntaController {

    @Autowired
    private PreguntaServices preguntaServices;

    @PostMapping("/agregar/{encuestaId}")
    public ResponseEntity<Preguntamodel>agregarPreguntaAEncuestsa(@PathVariable Long encuestaId, @RequestBody Preguntamodel pregunta) throws URISyntaxException {
        Preguntamodel nuevaPregunta = preguntaServices.agregarPreguntaAEncuesta(encuestaId,pregunta.getContenido());
        return ResponseEntity.created(new URI("/ap/pr"+nuevaPregunta.getId())).body(nuevaPregunta);
    }

    @GetMapping("/por-encuesta/{encuestaId}")
    public List<Preguntamodel> obtenerPreguntaPorEncuesta(@PathVariable Long encuestaId){
        return preguntaServices.obtenerPreguntasPorEncuesta(encuestaId);
    }
    @GetMapping("/{preguntaId}")
    public ResponseEntity<Preguntamodel>obtenerDetallesPregunta(@PathVariable Long preguntaId){
        return preguntaServices.obtenerDetallesPregunta(preguntaId).map(ResponseEntity::ok).orElseGet(()->ResponseEntity.notFound().build());
    }

    @PutMapping("/{preguntaId}/encuesta/{encuestaId}")
    public ResponseEntity<Preguntamodel>actualizarPregunta(@PathVariable Long preguntaId,@RequestBody Preguntamodel pregunta, @PathVariable Long encuestaId){
        Preguntamodel preguntaActualizada= preguntaServices.actualizarPregunta(preguntaId,pregunta.getContenido(),encuestaId);
        return preguntaActualizada != null ? ResponseEntity.ok(preguntaActualizada) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{preguntaId}")
    public ResponseEntity<Void>eliminarPregunta(@PathVariable Long preguntaId){
        preguntaServices.eliminarPregunta(preguntaId);
        return ResponseEntity.noContent().build();
    }

}
