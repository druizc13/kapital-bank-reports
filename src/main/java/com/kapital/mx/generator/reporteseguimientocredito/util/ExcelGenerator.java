package com.kapital.mx.generator.reporteseguimientocredito.util;

import com.kapital.mx.generator.reporteseguimientocredito.dto.ReporteRiesgosDTO;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.streaming.SXSSFSheet;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.function.Function;


public class ExcelGenerator {

    private static final Logger log = LoggerFactory.getLogger(ExcelGenerator.class);

    public static ByteArrayInputStream createExcel(List<ReporteRiesgosDTO> data) throws IOException {

        log.info("Excel Data info: " + data.size());

        SXSSFWorkbook workbook = new SXSSFWorkbook();
        SXSSFSheet sheet = workbook.createSheet("Reporte Riesgos");

        CellStyle dateStyle = workbook.createCellStyle();
        CreationHelper createHelper = workbook.getCreationHelper();
        dateStyle.setDataFormat(createHelper.createDataFormat().getFormat("yyyy/MM/dd"));

        sheet.trackAllColumnsForAutoSizing();
        createHeader(sheet);
        writeData(sheet, data, dateStyle);

        for (int i = 0; i < COLUMNS.size(); i++) {
            sheet.autoSizeColumn(i);
        }

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        workbook.write(out);
        workbook.close();
        workbook.dispose();

        return new ByteArrayInputStream(out.toByteArray());

    }

    private static class Column {
        String header;
        Function<ReporteRiesgosDTO, Object> mapper;

        Column(String header, Function<ReporteRiesgosDTO, Object> mapper) {
            this.header = header;
            this.mapper = mapper;
        }
    }

    private static final List<Column> COLUMNS = List.of(
            new Column("Folio del Crédito", ReporteRiesgosDTO::getFolioCredito),
            new Column("Folio de Cliente", ReporteRiesgosDTO::getFolioCliente),
            new Column("Identificador del Producto", ReporteRiesgosDTO::getIdProducto),
            new Column("Fecha de originación del crédito", ReporteRiesgosDTO::getFechaOriginacionCredito),
            new Column("Fecha de la reestructura o de inscripción en algún programa o facilidad", ReporteRiesgosDTO::getFechaReestructuraInscripcion),
            new Column("Fecha de fin de la reestructura, programa o facilidad", ReporteRiesgosDTO::getFechaFinReestructura),
            new Column("Estado de cuenta en papel", ReporteRiesgosDTO::getEstadoCuentaPapel),
            new Column("Etapas de Deterioro del Crédito Metodología General Estándar (Conforme al Art. 92 de la CUB)", ReporteRiesgosDTO::getEtapasDeterioroCredito),
            new Column("Tipo de Reestructura, Programa o Facilidad", ReporteRiesgosDTO::getTipoReestructuraPrograma),
            new Column("Medio de Adquisición del Crédito", ReporteRiesgosDTO::getMedioAdquisicionCredito),
            new Column("Quitas, Condonaciones, Bonificaciones y Descuentos", ReporteRiesgosDTO::getQuitasCondonaciones),
            new Column("Tasa de Interés Anual Asignada a la Línea Revolvente, a la fecha de corte", ReporteRiesgosDTO::getTasaInteresAnual),
            new Column("Límite de crédito al inicio del Período (conforme a la CUB Art. 92)", ReporteRiesgosDTO::getLimiteCreditoInicioPeriodo),
            new Column("Límite de crédito a la fecha de corte", ReporteRiesgosDTO::getLimiteCreditoFechaCorte),
            new Column("Límite de crédito a la fecha del cálculo de reservas (conforme a la CUB Art. 92)", ReporteRiesgosDTO::getLimiteCreditoFechaCalculoReservas),
            new Column("Saldo Total al inicio del Período (conforme a la CUB Art. 92)", ReporteRiesgosDTO::getSaldoTotalInicioPeriodo),
            new Column("Saldo Total del Crédito a la fecha de corte", ReporteRiesgosDTO::getSaldoTotalCreditoFechaCorte),
            new Column("Saldo total de promociones a meses sin intereses, al corte", ReporteRiesgosDTO::getSaldoTotalPromociones),
            new Column("Saldo total de cargos o promociones a meses con intereses, al corte", ReporteRiesgosDTO::getSaldoTotalCargos),
            new Column("Saldo Contable del Crédito Total al cierre del mes que se está reportando (conforme a la CUB Art. 92)", ReporteRiesgosDTO::getSaldoContableCredito),
            new Column("Importe promedio mensual de saldos diarios de la Línea Revolvente, al inicio del Período, sin IVA", ReporteRiesgosDTO::getImporteMensualLineaRevolventeInicioPeriodo),
            new Column("Importe promedio mensual de saldos diarios de Promociones Sin Intereses, al inicio del Período, sin IVA", ReporteRiesgosDTO::getImporteMensualPromocionesSinIntereses),
            new Column("Importe promedio mensual de saldos diarios de Promociones Con Intereses, al inicio del Período, sin IVA", ReporteRiesgosDTO::getImporteMensualPromocionesConIntereses),
            new Column("Importe promedio mensual de saldos diarios de la Línea Revolvente, a la fecha de corte, sin IVA", ReporteRiesgosDTO::getImporteMensualLineaRevolventeFechaCorte),
            new Column("Importe promedio mensual de saldos diarios de Promociones Sin Intereses, a la fecha de corte, sin IVA", ReporteRiesgosDTO::getImporteMensualPromocionesSinInteresesFechaCorte),
            new Column("Importe promedio mensual de saldos diarios de Promociones Con Intereses, a la fecha de corte, sin IVA", ReporteRiesgosDTO::getImporteMensualPromocionesConInteresesFechaCorte),
            new Column("Intereses Ordinarios de la Línea Revolvente, a la fecha de corte, sin IVA", ReporteRiesgosDTO::getInteresesOrdinariosLineaRevolvente),
            new Column("Pago exigido de Promociones a meses sin intereses, al corte", ReporteRiesgosDTO::getPagoExigidoPromocionesMesesSinIntereses),
            new Column("Pago exigido de cargos o promociones a meses con intereses, al corte", ReporteRiesgosDTO::getPagoExigidoCargosPromociones),
            new Column("Pago Mínimo al inicio del Período (conforme a la CUB Art. 92)", ReporteRiesgosDTO::getPagoMinimoInicioPeriodo),
            new Column("Pago para no generar intereses (PNGI), al inicio del periodo", ReporteRiesgosDTO::getPagoNoGenerarInteresesInicioPeriodo),
            new Column("Pago Mínimo, al corte", ReporteRiesgosDTO::getPagoMinimoCorte),
            new Column("Pago para no generar intereses (PNGI) al corte", ReporteRiesgosDTO::getPagoNoGenerarInteresesCorte),
            new Column("Pago realizado en el periodo inmediato anterior al que se reporta", ReporteRiesgosDTO::getPagoRealizadoPeriodoInmediato),
            new Column("Pagos Realizados al corte (conforme a la CUB Art. 92)", ReporteRiesgosDTO::getPagoRealizadoCorte),
            new Column("Pago Realizado por concepto de capital al corte", ReporteRiesgosDTO::getPagoRealizadoConceptoCapital),
            new Column("Pago Realizado por concepto de interés al corte", ReporteRiesgosDTO::getPagoRealizadoConceptoInteres),
            new Column("Pago Realizado por concepto de comisiones al corte", ReporteRiesgosDTO::getPagoRealizadoConceptoComisiones),
            new Column("Pago Realizado por concepto de comisiones por Falta de pago o Pago Tardío al corte", ReporteRiesgosDTO::getPagoRealizadoConceptoComisionesFaltaPago),
            new Column("Pago Realizado por otros conceptos (IVA y cualquier otro concepto) al corte", ReporteRiesgosDTO::getPagoRealizadoOtrosConceptos),
            new Column("CAT contenido en el estado de cuenta, al corte", ReporteRiesgosDTO::getCat),
            new Column("Indicador de crédito para CAT de Publicidad y Propaganda", ReporteRiesgosDTO::getIndicadorCreditoCat),
            new Column("Metodología Utilizada para el Cálculo de Reservas", ReporteRiesgosDTO::getMetodologiaCalculoReservas),
            new Column("Situación del Crédito", ReporteRiesgosDTO::getSituacionCredito),
            new Column("Indicador de consulta SIC", ReporteRiesgosDTO::getIndicadorConsultaSic),
            new Column("Número de meses desde la última consulta al SIC", ReporteRiesgosDTO::getNumeroMesesUltimaConsultaSic),
            new Column("Segmento de riesgo (conforme a CUB Art. 92)", ReporteRiesgosDTO::getSegmentoRiesgo),
            new Column("Indicador garantía", ReporteRiesgosDTO::getIndicadorGarantia),
            new Column("Relación del Acreditado con la Institución (conforme al Art. 73 de la LIC)", ReporteRiesgosDTO::getRelacionAcreditadoInstitucion),
            new Column("Meses de Atraso en el pago, al corte", ReporteRiesgosDTO::getMesesAtrasoPagoCorte),
            new Column("Monto a pagar a la institución (Conforme al Art. 92 de la CUB)", ReporteRiesgosDTO::getMontoPagarInstitucion),
            new Column("Monto a pagar en las sociedades de información crediticia (Conforme al Art. 92 de la CUB)", ReporteRiesgosDTO::getMontoPagarSociedades),
            new Column("Antigüedad de la Persona Acreditada con la institución (Conforme al Art. 92 de la CUB)", ReporteRiesgosDTO::getAntiguedadPersonaAcreditada),
            new Column("Meses transcurridos de atraso en las sociedades de información crediticia BKART (Conforme al Art. 92 de la CUB)", ReporteRiesgosDTO::getMesesTranscurridosAtraso),
            new Column("Meses desde la Apertura de la Cuenta", ReporteRiesgosDTO::getMesesAperturaCuenta),
            new Column("Plazo remanente (Conforme al Art. 92 de la CUB)", ReporteRiesgosDTO::getPlazoRemanente),
            new Column("Grupo veces del monto a pagar Gveces (Conforme al Art. 92 de la CUB)", ReporteRiesgosDTO::getGVeces),
            new Column("Impagos Consecutivos Anteriores ACT (Conforme al Art. 92 de la CUB)", ReporteRiesgosDTO::getAct),
            new Column("Impagos en los Últimos seis meses HIST (Conforme al Art. 92 de la CUB)", ReporteRiesgosDTO::getHist),
            new Column("Cambio de Etapa (Incumplimiento Subjetivo)", ReporteRiesgosDTO::getCambioEtapa),
            new Column("Tasa de Interés Anual cobrada a la o el cliente (CUB Art. 92 II Bis. b)", ReporteRiesgosDTO::getTasaInteresAnualCobrada),
            new Column("Probabilidad de Incumplimiento de la Persona Acreditada (conforme a la CUB Art. 92)", ReporteRiesgosDTO::getProbabilidadIncumplimientoPersonaAcreditada),
            new Column("Severidad de la Pérdida (conforme a la CUB Art. 92)", ReporteRiesgosDTO::getSeveridadPerdida),
            new Column("Exposición al Incumplimiento (conforme a la CUB Art. 92)", ReporteRiesgosDTO::getExposicionIncumplimiento),
            new Column("Reservas Metodología General Estándar - Horizonte 12 meses (conforme a la CUB Art. 92)", ReporteRiesgosDTO::getReservasMetodologia12meses),
            new Column("Reservas Metodología General Estándar Horizonte Vida Completa", ReporteRiesgosDTO::getReservasMetodologiaVidaCompleta),
            new Column("Etapa de Deterioro Metodología Interna Basada en la NIF C-16 (Conforme al Art. 92 de la CUB)", ReporteRiesgosDTO::getEtapaDeterioroMetodologia),
            new Column("Factor de Conversión de Crédito", ReporteRiesgosDTO::getFactorConversionCredito),
            new Column("Tasa de Descuento Metodología Interna Basada en la NIF C-16", ReporteRiesgosDTO::getTasaDescuentoMetodologia),
            new Column("Tasa de Interés Metodología Interna Basada en la NIF C-16", ReporteRiesgosDTO::getTasaInteresMetodologia),
            new Column("Tasa Prepago Anual Metodología Interna Basada en la NIF C-16", ReporteRiesgosDTO::getTasaPrepagoAnual),
            new Column("Probabilidad de Incumplimiento NIF C-16 (artículo 139 Bis 2 de la CUB)", ReporteRiesgosDTO::getProbabilidadIncumplimientoNifc16),
            new Column("Severidad de la Pérdida NIF C-16 (artículo 139 Bis 2 de la CUB)", ReporteRiesgosDTO::getSeveridadPerdidaMetodologiaNifc16),
            new Column("Exposición al Incumplimiento NIF C-16 (artículo 139 Bis 2 de la CUB)", ReporteRiesgosDTO::getExposicionIncumplimientoMetodologiaNifc16),
            new Column("Reservas Metodología Interna NIF C-16 Horizonte 12 meses (artículo 139 Bis 2 de la CUB)", ReporteRiesgosDTO::getReservasMetodologiaNifc1612meses),
            new Column("Reservas Metodología Interna NIF C-16 Horizonte Vida Completa", ReporteRiesgosDTO::getReservasMetodologiaNifc16HorizonteVida),
            new Column("Reservas Totales Generales a Constituir Metodología Interna NIF C-16 (CUB Art. 92)", ReporteRiesgosDTO::getReservasTotalesGeneralesNifc16),
            new Column("Probabilidad de Incumplimiento Metodología Interna de Capital", ReporteRiesgosDTO::getProbabilidadIncumplimientoMetodologiaInterna),
            new Column("Severidad de la Pérdida Metodología Interna de Capital", ReporteRiesgosDTO::getSeveridadPerdidaMetodologia),
            new Column("Exposición al Incumplimiento Metodología Interno de Capital", ReporteRiesgosDTO::getExposicionIncumplimientoMetodologia),
            new Column("Requerimiento de Capital", ReporteRiesgosDTO::getRequerimientoCapital),
            new Column("Reservas Adicionales", ReporteRiesgosDTO::getReservasAdicionales),
            new Column("Visualización o descarga desde el correo electrónico del estado de cuenta del periodo inmediato al corte", ReporteRiesgosDTO::getVisualizacionDescargaCorreo),
            new Column("Visualización o descarga desde la aplicación móvil del estado de cuenta del periodo inmediato al corte", ReporteRiesgosDTO::getVisualizacionDescargaAplicacion),
            new Column("Visualización o descarga desde sitio web del estado de cuenta del periodo inmediato al corte", ReporteRiesgosDTO::getVisualizacionSitioWeb),
            new Column("Monto exigido por concepto de comisiones al corte", ReporteRiesgosDTO::getMontoExigidoPorComisiones),
            new Column("Monto exigido por concepto de comisiones por Falta de pago o Pago Tardío al corte", ReporteRiesgosDTO::getMontoExigidoFaltaPago)

    );


    private static void createHeader(Sheet sheet) {
        Row headerRow = sheet.createRow(0);

        for (int i = 0; i < COLUMNS.size(); i++) {
            headerRow.createCell(i).setCellValue(COLUMNS.get(i).header);
        }
    }

    private static void writeData(Sheet sheet, List<ReporteRiesgosDTO> data, CellStyle dateStyle) {

        int rowIdx = 1;

        for (ReporteRiesgosDTO item : data) {
            Row row = sheet.createRow(rowIdx++);
            int col = 0;

            for (Column column : COLUMNS) {

                Cell cell = row.createCell(col++);
                Object value = column.mapper.apply(item);

                if (value == null) {
                    cell.setCellValue("");
                }
                else if (value instanceof LocalDateTime) {
                    cell.setCellValue(java.sql.Timestamp.valueOf((LocalDateTime) value));
                    cell.setCellStyle(dateStyle);
                }
                else if (value instanceof Number) {
                    cell.setCellValue(((Number) value).doubleValue());
                }
                else {
                    cell.setCellValue(value.toString());
                }
            }
        }
    }

    /** private static void writeData(Sheet sheet, List<ReporteRiesgosDTO> data, CellStyle dateStyle) {

        int rowIdx = 1;

        for (ReporteRiesgosDTO item : data) {
            Row row = sheet.createRow(rowIdx++);
            int col = 0;

                for (Column column : COLUMNS) {

                    Cell cell = row.createCell(col++);
                    Object value = column.mapper.apply(item);

                    if (value == null) {
                        cell.setCellValue("");
                    }
                    else if (value instanceof LocalDateTime) {
                        cell.setCellValue(java.sql.Timestamp.valueOf((LocalDateTime) value));
                        cell.setCellStyle(dateStyle);
                    }
                    else if (value instanceof Number) {
                        cell.setCellValue(((Number) value).doubleValue());
                    }
                    else {
                        cell.setCellValue(value.toString());
                    }
            }
                row.createCell(col++).setCellValue(item.getFolioCredito() != null ? item.getFolioCredito() : "");
                row.createCell(col++).setCellValue(item.getFolioCliente() != null ? item.getFolioCliente() : "");
                row.createCell(col++).setCellValue(item.getIdProducto() != null ? item.getIdProducto() : "");
                row.createCell(col++).setCellValue(item.getFechaOriginacionCredito() != null ? item.getFechaOriginacionCredito().toString() : "");
                row.createCell(col++).setCellValue(item.getFechaReestructuraInscripcion() != null ? item.getFechaReestructuraInscripcion().toString() : "");
                row.createCell(col++).setCellValue(item.getFechaFinReestructura() != null ? item.getFechaFinReestructura().toString() : "");
                row.createCell(col++).setCellValue(item.getEstadoCuentaPapel() != null ? item.getEstadoCuentaPapel().toString() : "");
                row.createCell(col++).setCellValue(item.getEtapasDeterioroCredito() != null ? item.getEtapasDeterioroCredito().toString() : "");
                row.createCell(col++).setCellValue(item.getTipoReestructuraPrograma() != null ? item.getTipoReestructuraPrograma().toString() : "");
                row.createCell(col++).setCellValue(item.getMedioAdquisicionCredito() != null ? item.getMedioAdquisicionCredito() : "");
                row.createCell(col++).setCellValue(item.getQuitasCondonaciones() != null ? item.getQuitasCondonaciones().toString() : "");
                row.createCell(col++).setCellValue(item.getTasaInteresAnual() != null ? item.getTasaInteresAnual().toString() : "");
                row.createCell(col++).setCellValue(item.getLimiteCreditoInicioPeriodo() != null ? item.getLimiteCreditoInicioPeriodo().toString() : "");
                row.createCell(col++).setCellValue(item.getLimiteCreditoFechaCorte() != null ? item.getLimiteCreditoFechaCorte().toString() : "");
                row.createCell(col++).setCellValue(item.getLimiteCreditoFechaCalculoReservas() != null ? item.getLimiteCreditoFechaCalculoReservas().toString() : "");
                row.createCell(col++).setCellValue(item.getSaldoTotalInicioPeriodo() != null ? item.getSaldoTotalInicioPeriodo().toString() : "");
                row.createCell(col++).setCellValue(item.getSaldoTotalCreditoFechaCorte() != null ? item.getSaldoTotalCreditoFechaCorte().toString() : "");
                row.createCell(col++).setCellValue(item.getSaldoTotalPromociones() != null ? item.getSaldoTotalPromociones().toString() : "");
                row.createCell(col++).setCellValue(item.getSaldoTotalCargos() != null ? item.getSaldoTotalCargos().toString() : "");
                row.createCell(col++).setCellValue(item.getSaldoContableCredito() != null ? item.getSaldoContableCredito().toString() : "");
                row.createCell(col++).setCellValue(item.getImporteMensualLineaRevolventeInicioPeriodo() != null ? item.getImporteMensualLineaRevolventeInicioPeriodo() : "");
                row.createCell(col++).setCellValue(item.getImporteMensualPromocionesSinIntereses() != null ? item.getImporteMensualPromocionesSinIntereses() : "");
                row.createCell(col++).setCellValue(item.getImporteMensualPromocionesConIntereses() != null ? item.getImporteMensualPromocionesConIntereses() : "");
                row.createCell(col++).setCellValue(item.getImporteMensualLineaRevolventeFechaCorte() != null ? item.getImporteMensualLineaRevolventeFechaCorte() : "");
                row.createCell(col++).setCellValue(item.getImporteMensualPromocionesSinInteresesFechaCorte() != null ? item.getImporteMensualPromocionesSinInteresesFechaCorte() : "");
                row.createCell(col++).setCellValue(item.getImporteMensualPromocionesConInteresesFechaCorte() != null ? item.getImporteMensualPromocionesConInteresesFechaCorte() : "");
                row.createCell(col++).setCellValue(item.getInteresesOrdinariosLineaRevolvente() != null ? item.getInteresesOrdinariosLineaRevolvente() : "");
                row.createCell(col++).setCellValue(item.getPagoExigidoPromocionesMesesSinIntereses() != null ? item.getPagoExigidoPromocionesMesesSinIntereses().toString() : "");
                row.createCell(col++).setCellValue(item.getPagoExigidoCargosPromociones() != null ? item.getPagoExigidoCargosPromociones().toString() : "");
                row.createCell(col++).setCellValue(item.getPagoMinimoInicioPeriodo() != null ? item.getPagoMinimoInicioPeriodo().toString() : "");
                row.createCell(col++).setCellValue(item.getPagoNoGenerarInteresesInicioPeriodo() != null ? item.getPagoNoGenerarInteresesInicioPeriodo().toString() : "");
                row.createCell(col++).setCellValue(item.getPagoMinimoCorte() != null ? item.getPagoMinimoCorte().toString() : "");
                row.createCell(col++).setCellValue(item.getPagoNoGenerarInteresesCorte() != null ? item.getPagoNoGenerarInteresesCorte().toString() : "");
                row.createCell(col++).setCellValue(item.getPagoRealizadoPeriodoInmediato() != null ? item.getPagoRealizadoPeriodoInmediato().toString() : "");
                row.createCell(col++).setCellValue(item.getPagoRealizadoCorte() != null ? item.getPagoRealizadoCorte() : "");
                row.createCell(col++).setCellValue(item.getPagoRealizadoConceptoCapital() != null ? item.getPagoRealizadoConceptoCapital().toString() : "");
                row.createCell(col++).setCellValue(item.getPagoRealizadoConceptoInteres() != null ? item.getPagoRealizadoConceptoInteres().toString() : "");
                row.createCell(col++).setCellValue(item.getPagoRealizadoConceptoComisiones() != null ? item.getPagoRealizadoConceptoComisiones().toString() : "");
                row.createCell(col++).setCellValue(item.getPagoRealizadoConceptoComisionesFaltaPago() != null ? item.getPagoRealizadoConceptoComisionesFaltaPago().toString() : "");
                row.createCell(col++).setCellValue(item.getPagoRealizadoOtrosConceptos() != null ? item.getPagoRealizadoOtrosConceptos() : "");
                row.createCell(col++).setCellValue(item.getCat() != null ? item.getCat() : "");
                row.createCell(col++).setCellValue(item.getIndicadorCreditoCat() != null ? item.getIndicadorCreditoCat().toString() : "");
                row.createCell(col++).setCellValue(item.getMetodologiaCalculoReservas() != null ? item.getMetodologiaCalculoReservas().toString() : "");
                row.createCell(col++).setCellValue(item.getSituacionCredito() != null ? item.getSituacionCredito() : "");
                row.createCell(col++).setCellValue(item.getIndicadorConsultaSic() != null ? item.getIndicadorConsultaSic().toString() : "");
                row.createCell(col++).setCellValue(item.getNumeroMesesUltimaConsultaSic() != null ? item.getNumeroMesesUltimaConsultaSic().toString() : "");
                row.createCell(col++).setCellValue(item.getSegmentoRiesgo() != null ? item.getSegmentoRiesgo().toString() : "");
                row.createCell(col++).setCellValue(item.getIndicadorGarantia() != null ? item.getIndicadorGarantia().toString() : "");
                row.createCell(col++).setCellValue(item.getRelacionAcreditadoInstitucion() != null ? item.getRelacionAcreditadoInstitucion().toString() : "");
                row.createCell(col++).setCellValue(item.getMesesAtrasoPagoCorte() != null ? item.getMesesAtrasoPagoCorte().toString() : "");
                row.createCell(col++).setCellValue(item.getMontoPagarInstitucion() != null ? item.getMontoPagarInstitucion().toString() : "");
                row.createCell(col++).setCellValue(item.getMontoPagarSociedades() != null ? item.getMontoPagarSociedades().toString() : "");
                row.createCell(col++).setCellValue(item.getAntiguedadPersonaAcreditada() != null ? item.getAntiguedadPersonaAcreditada().toString() : "");
                row.createCell(col++).setCellValue(item.getMesesTranscurridosAtraso() != null ? item.getMesesTranscurridosAtraso().toString() : "");
                row.createCell(col++).setCellValue(item.getMesesAperturaCuenta() != null ? item.getMesesAperturaCuenta().toString() : "");
                row.createCell(col++).setCellValue(item.getPlazoRemanente() != null ? item.getPlazoRemanente().toString() : "");
                row.createCell(col++).setCellValue(item.getGVeces() != null ? item.getGVeces().toString() : "");
                row.createCell(col++).setCellValue(item.getAct() != null ? item.getAct() : "");
                row.createCell(col++).setCellValue(item.getHist() != null ? item.getHist() : "");
                row.createCell(col++).setCellValue(item.getCambioEtapa() != null ? item.getCambioEtapa().toString() : "");
                row.createCell(col++).setCellValue(item.getTasaInteresAnualCobrada() != null ? item.getTasaInteresAnualCobrada().toString() : "");
                row.createCell(col++).setCellValue(item.getProbabilidadIncumplimientoPersonaAcreditada() != null ? item.getProbabilidadIncumplimientoPersonaAcreditada().toString() : "");
                row.createCell(col++).setCellValue(item.getSeveridadPerdida() != null ? item.getSeveridadPerdida().toString() : "");
                row.createCell(col++).setCellValue(item.getExposicionIncumplimiento() != null ? item.getExposicionIncumplimiento().toString() : "");
                row.createCell(col++).setCellValue(item.getReservasMetodologia12meses() != null ? item.getReservasMetodologia12meses().toString() : "");
                row.createCell(col++).setCellValue(item.getReservasMetodologiaVidaCompleta() != null ? item.getReservasMetodologiaVidaCompleta().toString() : "");
                row.createCell(col++).setCellValue(item.getEtapaDeterioroMetodologia() != null ? item.getEtapaDeterioroMetodologia().toString() : "");
                row.createCell(col++).setCellValue(item.getFactorConversionCredito() != null ? item.getFactorConversionCredito().toString() : "");
                row.createCell(col++).setCellValue(item.getTasaDescuentoMetodologia() != null ? item.getTasaDescuentoMetodologia().toString() : "");
                row.createCell(col++).setCellValue(item.getTasaInteresMetodologia() != null ? item.getTasaInteresMetodologia().toString() : "");
                row.createCell(col++).setCellValue(item.getTasaPrepagoAnual() != null ? item.getTasaPrepagoAnual().toString() : "");
                row.createCell(col++).setCellValue(item.getProbabilidadIncumplimientoNifc16() != null ? item.getProbabilidadIncumplimientoNifc16().toString() : "");
                row.createCell(col++).setCellValue(item.getSeveridadPerdidaMetodologiaNifc16() != null ? item.getSeveridadPerdidaMetodologiaNifc16().toString() : "");
                row.createCell(col++).setCellValue(item.getExposicionIncumplimientoMetodologiaNifc16() != null ? item.getExposicionIncumplimientoMetodologiaNifc16().toString() : "");
                row.createCell(col++).setCellValue(item.getReservasMetodologiaNifc1612meses() != null ? item.getReservasMetodologiaNifc1612meses().toString() : "");
                row.createCell(col++).setCellValue(item.getReservasMetodologiaNifc16HorizonteVida() != null ? item.getReservasMetodologiaNifc16HorizonteVida().toString() : "");
                row.createCell(col++).setCellValue(item.getReservasTotalesGeneralesNifc16() != null ? item.getReservasTotalesGeneralesNifc16().toString() : "");
                row.createCell(col++).setCellValue(item.getProbabilidadIncumplimientoMetodologiaInterna() != null ? item.getProbabilidadIncumplimientoMetodologiaInterna().toString() : "");
                row.createCell(col++).setCellValue(item.getSeveridadPerdidaMetodologia() != null ? item.getSeveridadPerdidaMetodologia().toString() : "");
                row.createCell(col++).setCellValue(item.getExposicionIncumplimientoMetodologia() != null ? item.getExposicionIncumplimientoMetodologia().toString() : "");
                row.createCell(col++).setCellValue(item.getRequerimientoCapital() != null ? item.getRequerimientoCapital().toString() : "");
                row.createCell(col++).setCellValue(item.getReservasAdicionales() != null ? item.getReservasAdicionales().toString() : "");
                row.createCell(col++).setCellValue(item.getVisualizacionDescargaCorreo() != null ? item.getVisualizacionDescargaCorreo().toString() : "");
                row.createCell(col++).setCellValue(item.getVisualizacionDescargaAplicacion() != null ? item.getVisualizacionDescargaAplicacion().toString() : "");
                row.createCell(col++).setCellValue(item.getVisualizacionSitioWeb() != null ? item.getVisualizacionSitioWeb().toString() : "");
                row.createCell(col++).setCellValue(item.getMontoExigidoPorComisiones() != null ? item.getMontoExigidoPorComisiones().toString() : "");
                row.createCell(col++).setCellValue(item.getMontoExigidoFaltaPago() != null ? item.getMontoExigidoFaltaPago().toString() : "");
                
        }
    }
**/
}