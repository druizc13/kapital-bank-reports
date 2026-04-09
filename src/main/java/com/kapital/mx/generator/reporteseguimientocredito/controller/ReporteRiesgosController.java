package com.kapital.mx.generator.reporteseguimientocredito.controller;

import com.kapital.mx.generator.reporteseguimientocredito.dto.ReporteRiesgosDTO;
import com.kapital.mx.generator.reporteseguimientocredito.service.ReporteRiesgosService;
import com.kapital.mx.generator.reporteseguimientocredito.util.ExcelGenerator;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/reportes")
public class ReporteRiesgosController {

    private final ReporteRiesgosService service;

    public ReporteRiesgosController(ReporteRiesgosService service){
        this.service = service;
    }

    @GetMapping("/riesgos")
    public List<ReporteRiesgosDTO> obtenerReporte(){
        return service.obtenerReporteRiesgos();
    }

    @GetMapping("/riesgos/excel")
    public ResponseEntity<byte[]> descargarExcel() throws IOException {

        List<ReporteRiesgosDTO> data = service.obtenerReporteRiesgos();

        ByteArrayInputStream excel = ExcelGenerator.createExcel(data);

        HttpHeaders headers = new HttpHeaders();
        headers.add("Content-Disposition", "attachment; filename=reporte_riesgos.xlsx");

        return ResponseEntity
                .ok()
                .headers(headers)
                .body(excel.readAllBytes());
    }


}
