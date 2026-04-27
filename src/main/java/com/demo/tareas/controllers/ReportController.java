package com.demo.tareas.controllers;

import com.demo.tareas.report.ReportModel;
import com.demo.tareas.report.ReportService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.demo.tareas.report.ReportRequestModel;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.type.TypeReference;

import java.util.Map;

@RestController
public class ReportController {
    private final ReportService service;

    public ReportController(ReportService service) {
        this.service = service;
    }

    @GetMapping("/reporte")
    public ResponseEntity<Map<String, String>> generarReporte(
            @RequestParam String tipoReporte,
            @RequestParam String tipoEnvio,
            @RequestParam String destino) {

        ReportModel r = new ReportModel("Demo", "Contenido");

        service.generarYEnviar(r, destino, tipoReporte, tipoEnvio);

        return ResponseEntity
                .status(200)
                .body(Map.of("status", "200", "mensaje", "OK"));
    }

    @PostMapping("/reporte/1")
    public ResponseEntity<Map<String, String>> hello1(@RequestBody String request) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            Map<String, String> data = mapper.readValue(request, new TypeReference<Map<String, String>>() {});

            String tipoReporte = data.get("tipoReporte");
            String tipoEnvio = data.get("tipoEnvio");
            String destino = data.get("destino");
            String titulo = data.get("titulo");

            ReportModel r = new ReportModel(titulo != null ? titulo : "Demo", "Contenido");
            service.generarYEnviar(r, destino, tipoReporte, tipoEnvio);

            return ResponseEntity.status(200).body(Map.of("status", "200", "mensaje", "OK"));
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(400).body(Map.of("status", "400", "mensaje", "Error procesando el JSON"));
        }
    }

    @PostMapping("/reporte")
    public ResponseEntity<Map<String, String>> hello2(@RequestBody Map<String, Object> request) {
        String tipoReporte = (String) request.get("tipoReporte");
        String tipoEnvio = (String) request.get("tipoEnvio");
        String destino = (String) request.get("destino");
        String titulo = (String) request.get("titulo");

        ReportModel r = new ReportModel(titulo != null ? titulo : "Demo", "Contenido");
        service.generarYEnviar(r, destino, tipoReporte, tipoEnvio);

        return ResponseEntity.status(200).body(Map.of("status", "200", "mensaje", "OK"));
    }

    @PostMapping("/report/2")
    public ResponseEntity<Map<String, String>> hello3(@RequestBody ReportRequestModel request) {
        String tipoReporte = request.getTipoReporte();
        String tipoEnvio = request.getTipoEnvio();
        String destino = request.getDestino();
        String titulo = request.getTitulo();

        ReportModel r = new ReportModel(titulo != null ? titulo : "Demo", "Contenido");
        service.generarYEnviar(r, destino, tipoReporte, tipoEnvio);

        return ResponseEntity.status(200).body(Map.of("status", "200", "mensaje", "OK"));
    }
}
