package com.semana3java.sistemaencuestasbackend.Controllers;

import com.semana3java.sistemaencuestasbackend.Services.RespuestaServices;
import com.semana3java.sistemaencuestasbackend.models.Respuestamodel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Optional;

@CrossOrigin("*")
@RestController
@RequestMapping("/api/respuestas")
public class RespuestaController {

    @Autowired
    private RespuestaServices respuestaServices;

    @PostMapping("/agregar/{preguntaId}")
    public ResponseEntity<Respuestamodel>agregarRespuestaAPregunta(@PathVariable Long preguntaId, @RequestBody Respuestamodel respuesta) throws URISyntaxException {
        Respuestamodel nuevaRespuesta= respuestaServices.agregarRespuestaAPreggunta(preguntaId,respuesta.getContenido());
        return ResponseEntity.created(new URI("/api/respuestas" + nuevaRespuesta.getId())).body(nuevaRespuesta);
    }

    @GetMapping("/por-pregunta/{preguntaId}")
    public List<Respuestamodel> obtenerRespuestaPorPregunta(@PathVariable Long preguntaId){
        return respuestaServices.obtenerRespuestaporPregunta(preguntaId);
    }

    @GetMapping("/{respuestaId}")
    public ResponseEntity<Respuestamodel>obtenerDetallesRespuesta(@PathVariable Long respuestaId){
        Optional<Respuestamodel>optionalRespuesta= respuestaServices.obtenerDetallesRespuesta(respuestaId);
        return optionalRespuesta.map(ResponseEntity::ok).orElseGet(()->ResponseEntity.notFound().build());
    }

    @PutMapping("/{respuestaId}")
    public ResponseEntity<Respuestamodel>actualizarRespuesta(@PathVariable Long respuestaId,@RequestBody Respuestamodel respuesta){
        Respuestamodel respuestaActualizada= respuestaServices.actualizarRespuesta(respuestaId,respuesta.getContenido());
        return respuestaServices != null ? ResponseEntity.ok(respuestaActualizada) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{respuestaId}")
    public ResponseEntity<Void> eliminarRespuesta(@PathVariable Long respuestaId){
        respuestaServices.eliminarRespuesta(respuestaId);
        return ResponseEntity.noContent().build();
    }


}
