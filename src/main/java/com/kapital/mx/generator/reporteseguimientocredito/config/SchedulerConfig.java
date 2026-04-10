package com.kapital.mx.generator.reporteseguimientocredito.config;

import com.kapital.mx.generator.reporteseguimientocredito.service.ReporteRiesgosService;
import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class SchedulerConfig {

    private final ReporteRiesgosService reporteRiesgosService;

    private static final Logger log = LoggerFactory.getLogger(SchedulerConfig.class);



    public SchedulerConfig(ReporteRiesgosService reporteRiesgosService) {
        this.reporteRiesgosService = reporteRiesgosService;
    }

    @PostConstruct
    public void init() {
        log.info("JOB loading...");
    }

    @Scheduled(cron = "${reporte.riesgos.cron}")
    public void ejecutar() {

        try {
            reporteRiesgosService.generarReporteRiesgos();

        } catch (Exception e) {
            log.error("Error in this JOB: Reporte Riesgos- " + e.getMessage());
        }

        log.info("JOB finished");
    }
}
