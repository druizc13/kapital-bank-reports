package com.kapital.mx.generator.reporteseguimientocredito.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public interface ReporteRiesgosInterface {

    String getFolioCredito();
    String getFolioCliente();
    String getIdProducto();

    LocalDateTime getFechaOriginacionCredito();
    LocalDateTime getFechaReestructuraInscripcion();
    LocalDateTime getFechaFinReestructura();

    Integer getEstadoCuentaPapel();
    Integer getEtapasDeterioroCredito();
    Integer getTipoReestructuraPrograma();
    String getMedioAdquisicionCredito();
    Integer getQuitasCondonaciones();

    BigDecimal getTasaInteresAnual();

    BigDecimal getLimiteCreditoInicioPeriodo();
    BigDecimal getLimiteCreditoFechaCorte();
    BigDecimal getLimiteCreditoFechaCalculoReservas();

    BigDecimal getSaldoTotalInicioPeriodo();
    BigDecimal getSaldoTotalCreditoFechaCorte();
    BigDecimal getSaldoTotalPromociones();
    BigDecimal getSaldoTotalCargos();
    BigDecimal getSaldoContableCredito();

    String getImporteMensualLineaRevolventeInicioPeriodo();
    String getImporteMensualPromocionesSinIntereses();
    String getImporteMensualPromocionesConIntereses();
    String getImporteMensualLineaRevolventeFechaCorte();
    String getImporteMensualPromocionesSinInteresesFechaCorte();
    String getImporteMensualPromocionesConInteresesFechaCorte();

    String getInteresOrdinarios();
    String getInteresesOrdinariosLineaRevolvente();
    String getInteresesOrdinariosPromocionesIntereses();

    BigDecimal getPagoExigidoPromocionesMesesSinIntereses();
    BigDecimal getPagoExigidoCargosPromociones();
    BigDecimal getPagoMinimoInicioPeriodo();
    BigDecimal getPagoNoGenerarInteresesInicioPeriodo();
    BigDecimal getPagoMinimoCorte();
    BigDecimal getPagoNoGenerarInteresesCorte();

    BigDecimal getPagoRealizadoPeriodoInmediato();
    String getPagoRealizadoCorte();

    BigDecimal getPagoRealizadoConceptoCapital();
    BigDecimal getPagoRealizadoConceptoInteres();
    BigDecimal getPagoRealizadoConceptoComisiones();
    BigDecimal getPagoRealizadoConceptoComisionesFaltaPago();
    String getPagoRealizadoOtrosConceptos();

    String getCat();
    Integer getIndicadorCreditoCat();
    Integer getMetodologiaCalculoReservas();

    String getSituacionCredito();

    Integer getIndicadorConsultaSic();
    Integer getNumeroMesesUltimaConsultaSic();
    Integer getSegmentoRiesgo();
    Integer getIndicadorGarantia();
    Integer getRelacionAcreditadoInstitucion();

    LocalDateTime getMesesAtrasoPagoCorte();
    BigDecimal getMontoPagarInstitucion();
    BigDecimal getMontoPagarSociedades();

    LocalDateTime getAntiguedadPersonaAcreditada();
    Integer getMesesTranscurridosAtraso();
    LocalDateTime getMesesAperturaCuenta();

    Integer getPlazoRemanente();
    Integer getGVeces();

    String getAct();
    String getHist();
    Integer getCambioEtapa();

    BigDecimal getTasaInteresAnualCobrada();

    Integer getProbabilidadIncumplimientoPersonaAcreditada();
    Integer getSeveridadPerdida();
    Integer getExposicionIncumplimiento();
    Integer getReservasMetodologia12meses();
    Integer getReservasMetodologiaVidaCompleta();
    Integer getReservasTotalesGenerales();
    Integer getEtapaDeterioroMetodologia();
    Integer getFactorConversionCredito();
    Integer getTasaDescuentoMetodologia();
    Integer getTasaInteresMetodologia();
    Integer getTasaPrepagoAnual();

    Integer getProbabilidadIncumplimientoNifc16();
    Integer getSeveridadPerdidaMetodologiaNifc16();
    Integer getExposicionIncumplimientoMetodologiaNifc16();
    Integer getReservasMetodologiaNifc1612meses();
    Integer getReservasMetodologiaNifc16HorizonteVida();
    Integer getReservasTotalesGeneralesNifc16();

    Integer getProbabilidadIncumplimientoMetodologiaInterna();
    Integer getSeveridadPerdidaMetodologia();
    Integer getExposicionIncumplimientoMetodologia();
    Integer getRequerimientoCapital();
    Integer getReservasAdicionales();

    Integer getVisualizacionDescargaCorreo();
    Integer getVisualizacionDescargaAplicacion();
    Integer getVisualizacionSitioWeb();

    BigDecimal getMontoExigidoPorComisiones();
    BigDecimal getMontoExigidoFaltaPago();
}
