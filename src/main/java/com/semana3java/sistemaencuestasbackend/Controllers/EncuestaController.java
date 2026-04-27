package com.semana3java.sistemaencuestasbackend.Controllers;

import com.semana3java.sistemaencuestasbackend.Services.EncuestaServices;
import com.semana3java.sistemaencuestasbackend.models.Encuestamodel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Optional;

@CrossOrigin("*")
@RestController
@RequestMapping("/api/encuestas")
public class EncuestaController {

    @Autowired
    private EncuestaServices encuestaServices;

    @PostMapping
    public ResponseEntity<Encuestamodel> crearEncuesta(@RequestBody Encuestamodel encuesta) throws URISyntaxException {
        Encuestamodel nuevaEncuesta= encuestaServices.CrearEncuesta(encuesta.getTitulo());
        return ResponseEntity.created(new URI("api/encuestas"+ nuevaEncuesta.getId())).body(nuevaEncuesta);
    }
    @GetMapping
    public List<Encuestamodel>obtenerTodaslasEncuestas(){
        return  encuestaServices.obtenerTodasLasEncuestas();
    }

    @GetMapping("/{encuestaId}")
    public ResponseEntity<Encuestamodel>obtenerDetallesEncuestas(@PathVariable Long encuestaId){
        Optional<Encuestamodel>optionalEncuestamodel = encuestaServices.obtenerDetallesEncuesta(encuestaId);
        return optionalEncuestamodel.map(ResponseEntity::ok).orElseGet(()->ResponseEntity.notFound().build());
    }

    @PutMapping("/{encuestaId}")
    public ResponseEntity<Encuestamodel>actualizarEncuesta(@PathVariable Long encuestaId, @RequestBody Encuestamodel encuesta){
        Encuestamodel encuestaActualizada= encuestaServices.actualizarEncuesta(encuestaId,encuesta.getTitulo());
        return encuestaActualizada != null ? ResponseEntity.ok(encuestaActualizada) : ResponseEntity.notFound().build();
    }
    @DeleteMapping("/{encuestaId}")
    public ResponseEntity<Void> eliminarEncuesta(@PathVariable Long encuestaId){
        encuestaServices.eliminarEncuesta(encuestaId);
        return ResponseEntity.noContent().build();
    }





}
