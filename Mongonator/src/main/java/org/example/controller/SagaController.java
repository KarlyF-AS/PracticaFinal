package org.example.controller;

import org.example.model.LosJojos;
import org.example.model.Saga;
import org.example.service.LosJojosService;
import org.example.service.SagaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/mongonator")
public class SagaController {

    @Autowired
    private SagaService sagaService;

    @Autowired
    private LosJojosService losJojosService;

    @GetMapping("/sagas")
    public List<Saga> getAllSagas() {
        return sagaService.findAll();
    }

    @GetMapping("/sagas/{id}")
    public ResponseEntity<Saga> getSagaById(@PathVariable Long id) {
        return sagaService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }


    @PostMapping("/sagas")
    public ResponseEntity<Saga> createSaga(@RequestBody Saga saga) {
        Saga guardada = sagaService.save(saga);
        return ResponseEntity.ok(guardada);
    }


    @PostMapping("/sagas/all")
    public ResponseEntity<List<Saga>> createAllSagas(@RequestBody List<Saga> sagas) {
        List<Saga> guardadas = sagaService.saveAll(sagas);
        return ResponseEntity.ok(guardadas);
    }

    @DeleteMapping("/sagas")
    public ResponseEntity<Void> deleteAllSagas() {
        sagaService.deleteAll();
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/losjojos")
    public ResponseEntity<LosJojos> createLosJojos(@RequestBody LosJojos losJojos) {
        LosJojos guardado = losJojosService.save(losJojos);
        return ResponseEntity.ok(guardado);
    }

    @GetMapping("/losjojos")
    public ResponseEntity<LosJojos> getLosJojos() {
        LosJojos losJojos = losJojosService.find();
        return losJojos != null ? ResponseEntity.ok(losJojos) : ResponseEntity.notFound().build();
    }

    @GetMapping("/exportar")
    public ResponseEntity<String> exportar() {
        sagaService.exportarJson();
        losJojosService.exportarJson();
        return ResponseEntity.ok("Archivos JSON generados");
    }
}