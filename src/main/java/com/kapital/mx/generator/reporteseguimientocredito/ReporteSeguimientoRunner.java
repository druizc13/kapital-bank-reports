/** package com.kapital.mx.generator.reporteseguimientocredito;

import com.kapital.mx.generator.reporteseguimientocredito.dto.ReporteRiesgosDTO;
import com.kapital.mx.generator.reporteseguimientocredito.service.ReporteRiesgosService;
import com.kapital.mx.generator.reporteseguimientocredito.util.ExcelGenerator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.io.ByteArrayInputStream;
import java.io.FileOutputStream;
import java.util.List;


@Component
public class ReporteSeguimientoRunner implements CommandLineRunner {

    @Autowired
    private ReporteRiesgosService service;

    @Override
    public void run(String... args) throws Exception {

        List<ReporteRiesgosDTO> data = service.obtenerReporteRiesgos();

        ByteArrayInputStream excel = ExcelGenerator.createExcel(data);

        FileOutputStream out = new FileOutputStream("reporte_riesgos_seccI.xlsx");

        byte[] buffer = new byte[1024];
        int bytesRead;

        while ((bytesRead = excel.read(buffer)) != -1) {
            out.write(buffer, 0, bytesRead);
        }

        out.close();
        excel.close();

        System.out.println("Excel generado correctamente");
    }

}
 **/