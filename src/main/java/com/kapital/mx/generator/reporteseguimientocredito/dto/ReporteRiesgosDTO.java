package com.kapital.mx.generator.reporteseguimientocredito.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class ReporteRiesgosDTO {

    private String folioCredito;
    private String folioCliente;
    private String idProducto;

    private LocalDateTime fechaOriginacionCredito;
    private LocalDateTime fechaReestructuraInscripcion;
    private LocalDateTime fechaFinReestructura;

    private Integer estadoCuentaPapel;
    private Integer etapasDeterioroCredito;
    private Integer tipoReestructuraPrograma;
    private String medioAdquisicionCredito;
    private Integer quitasCondonaciones;

    private BigDecimal tasaInteresAnual;

    private BigDecimal limiteCreditoInicioPeriodo;
    private BigDecimal limiteCreditoFechaCorte;
    private BigDecimal limiteCreditoFechaCalculoReservas;

    private BigDecimal saldoTotalInicioPeriodo;
    private BigDecimal saldoTotalCreditoFechaCorte;
    private BigDecimal saldoTotalPromociones;
    private BigDecimal saldoTotalCargos;
    private BigDecimal saldoContableCredito;

    private String importeMensualLineaRevolventeInicioPeriodo;
    private String importeMensualPromocionesSinIntereses;
    private String importeMensualPromocionesConIntereses;
    private String importeMensualLineaRevolventeFechaCorte;
    private String importeMensualPromocionesSinInteresesFechaCorte;
    private String importeMensualPromocionesConInteresesFechaCorte;

    private String interesOrdinarios;
    private String interesesOrdinariosLineaRevolvente;
    private String interesesOrdinariosPromocionesIntereses;

    private BigDecimal pagoExigidoPromocionesMesesSinIntereses;
    private BigDecimal pagoExigidoCargosPromociones;

    private BigDecimal pagoMinimoInicioPeriodo;
    private BigDecimal pagoNoGenerarInteresesInicioPeriodo;
    private BigDecimal pagoMinimoCorte;
    private BigDecimal pagoNoGenerarInteresesCorte;

    private BigDecimal pagoRealizadoPeriodoInmediato;
    private String pagoRealizadoCorte;

    private BigDecimal pagoRealizadoConceptoCapital;
    private BigDecimal pagoRealizadoConceptoInteres;
    private BigDecimal pagoRealizadoConceptoComisiones;
    private BigDecimal pagoRealizadoConceptoComisionesFaltaPago;
    private String pagoRealizadoOtrosConceptos;

    private String cat;
    private Integer indicadorCreditoCat;
    private Integer metodologiaCalculoReservas;

    private String situacionCredito;

    private Integer indicadorConsultaSic;
    private Integer numeroMesesUltimaConsultaSic;
    private Integer segmentoRiesgo;
    private Integer indicadorGarantia;
    private Integer relacionAcreditadoInstitucion;

    private LocalDateTime mesesAtrasoPagoCorte;
    private BigDecimal montoPagarInstitucion;
    private BigDecimal montoPagarSociedades;

    private LocalDateTime antiguedadPersonaAcreditada;
    private Integer mesesTranscurridosAtraso;
    private LocalDateTime mesesAperturaCuenta;

    private Integer plazoRemanente;
    private Integer GVeces;

    private String act;
    private String hist;
    private Integer cambioEtapa;

    private BigDecimal tasaInteresAnualCobrada;

    private Integer probabilidadIncumplimientoPersonaAcreditada;
    private Integer severidadPerdida;
    private Integer exposicionIncumplimiento;
    private Integer reservasMetodologia12meses;
    private Integer reservasMetodologiaVidaCompleta;
    private Integer reservasTotalesGenerales;
    private Integer etapaDeterioroMetodologia;
    private Integer factorConversionCredito;
    private Integer tasaDescuentoMetodologia;
    private Integer tasaInteresMetodologia;
    private Integer tasaPrepagoAnual;

    private Integer probabilidadIncumplimientoNifc16;
    private Integer severidadPerdidaMetodologiaNifc16;
    private Integer exposicionIncumplimientoMetodologiaNifc16;
    private Integer reservasMetodologiaNifc1612meses;
    private Integer reservasMetodologiaNifc16HorizonteVida;
    private Integer reservasTotalesGeneralesNifc16;

    private Integer probabilidadIncumplimientoMetodologiaInterna;
    private Integer severidadPerdidaMetodologia;
    private Integer exposicionIncumplimientoMetodologia;
    private Integer requerimientoCapital;
    private Integer reservasAdicionales;

    private Integer visualizacionDescargaCorreo;
    private Integer visualizacionDescargaAplicacion;
    private Integer visualizacionSitioWeb;

    private BigDecimal montoExigidoPorComisiones;
    private BigDecimal montoExigidoFaltaPago;

    public ReporteRiesgosDTO() {
    }


    public String getFolioCredito() {
        return folioCredito;
    }

    public void setFolioCredito(String folioCredito) {
        this.folioCredito = folioCredito;
    }

    public String getFolioCliente() {
        return folioCliente;
    }

    public void setFolioCliente(String folioCliente) {
        this.folioCliente = folioCliente;
    }

    public String getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(String idProducto) {
        this.idProducto = idProducto;
    }

    public LocalDateTime getFechaOriginacionCredito() {
        return fechaOriginacionCredito;
    }

    public void setFechaOriginacionCredito(LocalDateTime fechaOriginacionCredito) {
        this.fechaOriginacionCredito = fechaOriginacionCredito;
    }

    public LocalDateTime getFechaReestructuraInscripcion() {
        return fechaReestructuraInscripcion;
    }

    public void setFechaReestructuraInscripcion(LocalDateTime fechaReestructuraInscripcion) {
        this.fechaReestructuraInscripcion = fechaReestructuraInscripcion;
    }

    public LocalDateTime getFechaFinReestructura() {
        return fechaFinReestructura;
    }

    public void setFechaFinReestructura(LocalDateTime fechaFinReestructura) {
        this.fechaFinReestructura = fechaFinReestructura;
    }

    public Integer getEstadoCuentaPapel() {
        return estadoCuentaPapel;
    }

    public void setEstadoCuentaPapel(Integer estadoCuentaPapel) {
        this.estadoCuentaPapel = estadoCuentaPapel;
    }

    public Integer getEtapasDeterioroCredito() {
        return etapasDeterioroCredito;
    }

    public void setEtapasDeterioroCredito(Integer etapasDeterioroCredito) {
        this.etapasDeterioroCredito = etapasDeterioroCredito;
    }

    public Integer getTipoReestructuraPrograma() {
        return tipoReestructuraPrograma;
    }

    public void setTipoReestructuraPrograma(Integer tipoReestructuraPrograma) {
        this.tipoReestructuraPrograma = tipoReestructuraPrograma;
    }

    public String getMedioAdquisicionCredito() {
        return medioAdquisicionCredito;
    }

    public void setMedioAdquisicionCredito(String medioAdquisicionCredito) {
        this.medioAdquisicionCredito = medioAdquisicionCredito;
    }

    public Integer getQuitasCondonaciones() {
        return quitasCondonaciones;
    }

    public void setQuitasCondonaciones(Integer quitasCondonaciones) {
        this.quitasCondonaciones = quitasCondonaciones;
    }

    public BigDecimal getTasaInteresAnual() {
        return tasaInteresAnual;
    }

    public void setTasaInteresAnual(BigDecimal tasaInteresAnual) {
        this.tasaInteresAnual = tasaInteresAnual;
    }

    public BigDecimal getLimiteCreditoInicioPeriodo() {
        return limiteCreditoInicioPeriodo;
    }

    public void setLimiteCreditoInicioPeriodo(BigDecimal limiteCreditoInicioPeriodo) {
        this.limiteCreditoInicioPeriodo = limiteCreditoInicioPeriodo;
    }

    public BigDecimal getLimiteCreditoFechaCorte() {
        return limiteCreditoFechaCorte;
    }

    public void setLimiteCreditoFechaCorte(BigDecimal limiteCreditoFechaCorte) {
        this.limiteCreditoFechaCorte = limiteCreditoFechaCorte;
    }

    public BigDecimal getLimiteCreditoFechaCalculoReservas() {
        return limiteCreditoFechaCalculoReservas;
    }

    public void setLimiteCreditoFechaCalculoReservas(BigDecimal limiteCreditoFechaCalculoReservas) {
        this.limiteCreditoFechaCalculoReservas = limiteCreditoFechaCalculoReservas;
    }

    public BigDecimal getSaldoTotalInicioPeriodo() {
        return saldoTotalInicioPeriodo;
    }

    public void setSaldoTotalInicioPeriodo(BigDecimal saldoTotalInicioPeriodo) {
        this.saldoTotalInicioPeriodo = saldoTotalInicioPeriodo;
    }

    public BigDecimal getSaldoTotalCreditoFechaCorte() {
        return saldoTotalCreditoFechaCorte;
    }

    public void setSaldoTotalCreditoFechaCorte(BigDecimal saldoTotalCreditoFechaCorte) {
        this.saldoTotalCreditoFechaCorte = saldoTotalCreditoFechaCorte;
    }

    public BigDecimal getSaldoTotalPromociones() {
        return saldoTotalPromociones;
    }

    public void setSaldoTotalPromociones(BigDecimal saldoTotalPromociones) {
        this.saldoTotalPromociones = saldoTotalPromociones;
    }

    public BigDecimal getSaldoTotalCargos() {
        return saldoTotalCargos;
    }

    public void setSaldoTotalCargos(BigDecimal saldoTotalCargos) {
        this.saldoTotalCargos = saldoTotalCargos;
    }

    public BigDecimal getSaldoContableCredito() {
        return saldoContableCredito;
    }

    public void setSaldoContableCredito(BigDecimal saldoContableCredito) {
        this.saldoContableCredito = saldoContableCredito;
    }

    public String getImporteMensualLineaRevolventeInicioPeriodo() {
        return importeMensualLineaRevolventeInicioPeriodo;
    }

    public void setImporteMensualLineaRevolventeInicioPeriodo(String importeMensualLineaRevolventeInicioPeriodo) {
        this.importeMensualLineaRevolventeInicioPeriodo = importeMensualLineaRevolventeInicioPeriodo;
    }

    public String getImporteMensualPromocionesSinIntereses() {
        return importeMensualPromocionesSinIntereses;
    }

    public void setImporteMensualPromocionesSinIntereses(String importeMensualPromocionesSinIntereses) {
        this.importeMensualPromocionesSinIntereses = importeMensualPromocionesSinIntereses;
    }

    public String getImporteMensualPromocionesConIntereses() {
        return importeMensualPromocionesConIntereses;
    }

    public void setImporteMensualPromocionesConIntereses(String importeMensualPromocionesConIntereses) {
        this.importeMensualPromocionesConIntereses = importeMensualPromocionesConIntereses;
    }

    public String getImporteMensualLineaRevolventeFechaCorte() {
        return importeMensualLineaRevolventeFechaCorte;
    }

    public void setImporteMensualLineaRevolventeFechaCorte(String importeMensualLineaRevolventeFechaCorte) {
        this.importeMensualLineaRevolventeFechaCorte = importeMensualLineaRevolventeFechaCorte;
    }

    public String getImporteMensualPromocionesSinInteresesFechaCorte() {
        return importeMensualPromocionesSinInteresesFechaCorte;
    }

    public void setImporteMensualPromocionesSinInteresesFechaCorte(String importeMensualPromocionesSinInteresesFechaCorte) {
        this.importeMensualPromocionesSinInteresesFechaCorte = importeMensualPromocionesSinInteresesFechaCorte;
    }

    public String getImporteMensualPromocionesConInteresesFechaCorte() {
        return importeMensualPromocionesConInteresesFechaCorte;
    }

    public void setImporteMensualPromocionesConInteresesFechaCorte(String importeMensualPromocionesConInteresesFechaCorte) {
        this.importeMensualPromocionesConInteresesFechaCorte = importeMensualPromocionesConInteresesFechaCorte;
    }

    public String getInteresOrdinarios() {
        return interesOrdinarios;
    }

    public void setInteresOrdinarios(String interesOrdinarios) {
        this.interesOrdinarios = interesOrdinarios;
    }

    public String getInteresesOrdinariosLineaRevolvente() {
        return interesesOrdinariosLineaRevolvente;
    }

    public void setInteresesOrdinariosLineaRevolvente(String interesesOrdinariosLineaRevolvente) {
        this.interesesOrdinariosLineaRevolvente = interesesOrdinariosLineaRevolvente;
    }

    public String getInteresesOrdinariosPromocionesIntereses() {
        return interesesOrdinariosPromocionesIntereses;
    }

    public void setInteresesOrdinariosPromocionesIntereses(String interesesOrdinariosPromocionesIntereses) {
        this.interesesOrdinariosPromocionesIntereses = interesesOrdinariosPromocionesIntereses;
    }

    public BigDecimal getPagoExigidoPromocionesMesesSinIntereses() {
        return pagoExigidoPromocionesMesesSinIntereses;
    }

    public void setPagoExigidoPromocionesMesesSinIntereses(BigDecimal pagoExigidoPromocionesMesesSinIntereses) {
        this.pagoExigidoPromocionesMesesSinIntereses = pagoExigidoPromocionesMesesSinIntereses;
    }

    public BigDecimal getPagoExigidoCargosPromociones() {
        return pagoExigidoCargosPromociones;
    }

    public void setPagoExigidoCargosPromociones(BigDecimal pagoExigidoCargosPromociones) {
        this.pagoExigidoCargosPromociones = pagoExigidoCargosPromociones;
    }

    public BigDecimal getPagoMinimoInicioPeriodo() {
        return pagoMinimoInicioPeriodo;
    }

    public void setPagoMinimoInicioPeriodo(BigDecimal pagoMinimoInicioPeriodo) {
        this.pagoMinimoInicioPeriodo = pagoMinimoInicioPeriodo;
    }

    public BigDecimal getPagoNoGenerarInteresesInicioPeriodo() {
        return pagoNoGenerarInteresesInicioPeriodo;
    }

    public void setPagoNoGenerarInteresesInicioPeriodo(BigDecimal pagoNoGenerarInteresesInicioPeriodo) {
        this.pagoNoGenerarInteresesInicioPeriodo = pagoNoGenerarInteresesInicioPeriodo;
    }

    public BigDecimal getPagoMinimoCorte() {
        return pagoMinimoCorte;
    }

    public void setPagoMinimoCorte(BigDecimal pagoMinimoCorte) {
        this.pagoMinimoCorte = pagoMinimoCorte;
    }

    public BigDecimal getPagoNoGenerarInteresesCorte() {
        return pagoNoGenerarInteresesCorte;
    }

    public void setPagoNoGenerarInteresesCorte(BigDecimal pagoNoGenerarInteresesCorte) {
        this.pagoNoGenerarInteresesCorte = pagoNoGenerarInteresesCorte;
    }

    public BigDecimal getPagoRealizadoPeriodoInmediato() {
        return pagoRealizadoPeriodoInmediato;
    }

    public void setPagoRealizadoPeriodoInmediato(BigDecimal pagoRealizadoPeriodoInmediato) {
        this.pagoRealizadoPeriodoInmediato = pagoRealizadoPeriodoInmediato;
    }

    public String getPagoRealizadoCorte() {
        return pagoRealizadoCorte;
    }

    public void setPagoRealizadoCorte(String pagoRealizadoCorte) {
        this.pagoRealizadoCorte = pagoRealizadoCorte;
    }

    public BigDecimal getPagoRealizadoConceptoCapital() {
        return pagoRealizadoConceptoCapital;
    }

    public void setPagoRealizadoConceptoCapital(BigDecimal pagoRealizadoConceptoCapital) {
        this.pagoRealizadoConceptoCapital = pagoRealizadoConceptoCapital;
    }

    public BigDecimal getPagoRealizadoConceptoInteres() {
        return pagoRealizadoConceptoInteres;
    }

    public void setPagoRealizadoConceptoInteres(BigDecimal pagoRealizadoConceptoInteres) {
        this.pagoRealizadoConceptoInteres = pagoRealizadoConceptoInteres;
    }

    public BigDecimal getPagoRealizadoConceptoComisiones() {
        return pagoRealizadoConceptoComisiones;
    }

    public void setPagoRealizadoConceptoComisiones(BigDecimal pagoRealizadoConceptoComisiones) {
        this.pagoRealizadoConceptoComisiones = pagoRealizadoConceptoComisiones;
    }

    public BigDecimal getPagoRealizadoConceptoComisionesFaltaPago() {
        return pagoRealizadoConceptoComisionesFaltaPago;
    }

    public void setPagoRealizadoConceptoComisionesFaltaPago(BigDecimal pagoRealizadoConceptoComisionesFaltaPago) {
        this.pagoRealizadoConceptoComisionesFaltaPago = pagoRealizadoConceptoComisionesFaltaPago;
    }

    public String getPagoRealizadoOtrosConceptos() {
        return pagoRealizadoOtrosConceptos;
    }

    public void setPagoRealizadoOtrosConceptos(String pagoRealizadoOtrosConceptos) {
        this.pagoRealizadoOtrosConceptos = pagoRealizadoOtrosConceptos;
    }

    public String getCat() {
        return cat;
    }

    public void setCat(String cat) {
        this.cat = cat;
    }

    public Integer getIndicadorCreditoCat() {
        return indicadorCreditoCat;
    }

    public void setIndicadorCreditoCat(Integer indicadorCreditoCat) {
        this.indicadorCreditoCat = indicadorCreditoCat;
    }

    public Integer getMetodologiaCalculoReservas() {
        return metodologiaCalculoReservas;
    }

    public void setMetodologiaCalculoReservas(Integer metodologiaCalculoReservas) {
        this.metodologiaCalculoReservas = metodologiaCalculoReservas;
    }

    public String getSituacionCredito() {
        return situacionCredito;
    }

    public void setSituacionCredito(String situacionCredito) {
        this.situacionCredito = situacionCredito;
    }

    public Integer getIndicadorConsultaSic() {
        return indicadorConsultaSic;
    }

    public void setIndicadorConsultaSic(Integer indicadorConsultaSic) {
        this.indicadorConsultaSic = indicadorConsultaSic;
    }

    public Integer getNumeroMesesUltimaConsultaSic() {
        return numeroMesesUltimaConsultaSic;
    }

    public void setNumeroMesesUltimaConsultaSic(Integer numeroMesesUltimaConsultaSic) {
        this.numeroMesesUltimaConsultaSic = numeroMesesUltimaConsultaSic;
    }

    public Integer getSegmentoRiesgo() {
        return segmentoRiesgo;
    }

    public void setSegmentoRiesgo(Integer segmentoRiesgo) {
        this.segmentoRiesgo = segmentoRiesgo;
    }

    public Integer getIndicadorGarantia() {
        return indicadorGarantia;
    }

    public void setIndicadorGarantia(Integer indicadorGarantia) {
        this.indicadorGarantia = indicadorGarantia;
    }

    public Integer getRelacionAcreditadoInstitucion() {
        return relacionAcreditadoInstitucion;
    }

    public void setRelacionAcreditadoInstitucion(Integer relacionAcreditadoInstitucion) {
        this.relacionAcreditadoInstitucion = relacionAcreditadoInstitucion;
    }

    public LocalDateTime getMesesAtrasoPagoCorte() {
        return mesesAtrasoPagoCorte;
    }

    public void setMesesAtrasoPagoCorte(LocalDateTime mesesAtrasoPagoCorte) {
        this.mesesAtrasoPagoCorte = mesesAtrasoPagoCorte;
    }

    public BigDecimal getMontoPagarInstitucion() {
        return montoPagarInstitucion;
    }

    public void setMontoPagarInstitucion(BigDecimal montoPagarInstitucion) {
        this.montoPagarInstitucion = montoPagarInstitucion;
    }

    public BigDecimal getMontoPagarSociedades() {
        return montoPagarSociedades;
    }

    public void setMontoPagarSociedades(BigDecimal montoPagarSociedades) {
        this.montoPagarSociedades = montoPagarSociedades;
    }

    public LocalDateTime getAntiguedadPersonaAcreditada() {
        return antiguedadPersonaAcreditada;
    }

    public void setAntiguedadPersonaAcreditada(LocalDateTime antiguedadPersonaAcreditada) {
        this.antiguedadPersonaAcreditada = antiguedadPersonaAcreditada;
    }

    public Integer getMesesTranscurridosAtraso() {
        return mesesTranscurridosAtraso;
    }

    public void setMesesTranscurridosAtraso(Integer mesesTranscurridosAtraso) {
        this.mesesTranscurridosAtraso = mesesTranscurridosAtraso;
    }

    public LocalDateTime getMesesAperturaCuenta() {
        return mesesAperturaCuenta;
    }

    public void setMesesAperturaCuenta(LocalDateTime mesesAperturaCuenta) {
        this.mesesAperturaCuenta = mesesAperturaCuenta;
    }

    public Integer getPlazoRemanente() {
        return plazoRemanente;
    }

    public void setPlazoRemanente(Integer plazoRemanente) {
        this.plazoRemanente = plazoRemanente;
    }

    public Integer getGVeces() {
        return GVeces;
    }

    public void setGVeces(Integer GVeces) {
        this.GVeces = GVeces;
    }

    public String getAct() {
        return act;
    }

    public void setAct(String act) {
        this.act = act;
    }

    public String getHist() {
        return hist;
    }

    public void setHist(String hist) {
        this.hist = hist;
    }

    public Integer getCambioEtapa() {
        return cambioEtapa;
    }

    public void setCambioEtapa(Integer cambioEtapa) {
        this.cambioEtapa = cambioEtapa;
    }

    public BigDecimal getTasaInteresAnualCobrada() {
        return tasaInteresAnualCobrada;
    }

    public void setTasaInteresAnualCobrada(BigDecimal tasaInteresAnualCobrada) {
        this.tasaInteresAnualCobrada = tasaInteresAnualCobrada;
    }

    public Integer getProbabilidadIncumplimientoPersonaAcreditada() {
        return probabilidadIncumplimientoPersonaAcreditada;
    }

    public void setProbabilidadIncumplimientoPersonaAcreditada(Integer probabilidadIncumplimientoPersonaAcreditada) {
        this.probabilidadIncumplimientoPersonaAcreditada = probabilidadIncumplimientoPersonaAcreditada;
    }

    public Integer getSeveridadPerdida() {
        return severidadPerdida;
    }

    public void setSeveridadPerdida(Integer severidadPerdida) {
        this.severidadPerdida = severidadPerdida;
    }

    public Integer getExposicionIncumplimiento() {
        return exposicionIncumplimiento;
    }

    public void setExposicionIncumplimiento(Integer exposicionIncumplimiento) {
        this.exposicionIncumplimiento = exposicionIncumplimiento;
    }

    public Integer getReservasMetodologia12meses() {
        return reservasMetodologia12meses;
    }

    public void setReservasMetodologia12meses(Integer reservasMetodologia12meses) {
        this.reservasMetodologia12meses = reservasMetodologia12meses;
    }

    public Integer getReservasMetodologiaVidaCompleta() {
        return reservasMetodologiaVidaCompleta;
    }

    public void setReservasMetodologiaVidaCompleta(Integer reservasMetodologiaVidaCompleta) {
        this.reservasMetodologiaVidaCompleta = reservasMetodologiaVidaCompleta;
    }

    public Integer getReservasTotalesGenerales() {
        return reservasTotalesGenerales;
    }

    public void setReservasTotalesGenerales(Integer reservasTotalesGenerales) {
        this.reservasTotalesGenerales = reservasTotalesGenerales;
    }

    public Integer getEtapaDeterioroMetodologia() {
        return etapaDeterioroMetodologia;
    }

    public void setEtapaDeterioroMetodologia(Integer etapaDeterioroMetodologia) {
        this.etapaDeterioroMetodologia = etapaDeterioroMetodologia;
    }

    public Integer getFactorConversionCredito() {
        return factorConversionCredito;
    }

    public void setFactorConversionCredito(Integer factorConversionCredito) {
        this.factorConversionCredito = factorConversionCredito;
    }

    public Integer getTasaDescuentoMetodologia() {
        return tasaDescuentoMetodologia;
    }

    public void setTasaDescuentoMetodologia(Integer tasaDescuentoMetodologia) {
        this.tasaDescuentoMetodologia = tasaDescuentoMetodologia;
    }

    public Integer getTasaInteresMetodologia() {
        return tasaInteresMetodologia;
    }

    public void setTasaInteresMetodologia(Integer tasaInteresMetodologia) {
        this.tasaInteresMetodologia = tasaInteresMetodologia;
    }

    public Integer getTasaPrepagoAnual() {
        return tasaPrepagoAnual;
    }

    public void setTasaPrepagoAnual(Integer tasaPrepagoAnual) {
        this.tasaPrepagoAnual = tasaPrepagoAnual;
    }

    public Integer getProbabilidadIncumplimientoNifc16() {
        return probabilidadIncumplimientoNifc16;
    }

    public void setProbabilidadIncumplimientoNifc16(Integer probabilidadIncumplimientoNifc16) {
        this.probabilidadIncumplimientoNifc16 = probabilidadIncumplimientoNifc16;
    }

    public Integer getSeveridadPerdidaMetodologiaNifc16() {
        return severidadPerdidaMetodologiaNifc16;
    }

    public void setSeveridadPerdidaMetodologiaNifc16(Integer severidadPerdidaMetodologiaNifc16) {
        this.severidadPerdidaMetodologiaNifc16 = severidadPerdidaMetodologiaNifc16;
    }

    public Integer getExposicionIncumplimientoMetodologiaNifc16() {
        return exposicionIncumplimientoMetodologiaNifc16;
    }

    public void setExposicionIncumplimientoMetodologiaNifc16(Integer exposicionIncumplimientoMetodologiaNifc16) {
        this.exposicionIncumplimientoMetodologiaNifc16 = exposicionIncumplimientoMetodologiaNifc16;
    }

    public Integer getReservasMetodologiaNifc1612meses() {
        return reservasMetodologiaNifc1612meses;
    }

    public void setReservasMetodologiaNifc1612meses(Integer reservasMetodologiaNifc1612meses) {
        this.reservasMetodologiaNifc1612meses = reservasMetodologiaNifc1612meses;
    }

    public Integer getReservasMetodologiaNifc16HorizonteVida() {
        return reservasMetodologiaNifc16HorizonteVida;
    }

    public void setReservasMetodologiaNifc16HorizonteVida(Integer reservasMetodologiaNifc16HorizonteVida) {
        this.reservasMetodologiaNifc16HorizonteVida = reservasMetodologiaNifc16HorizonteVida;
    }

    public Integer getReservasTotalesGeneralesNifc16() {
        return reservasTotalesGeneralesNifc16;
    }

    public void setReservasTotalesGeneralesNifc16(Integer reservasTotalesGeneralesNifc16) {
        this.reservasTotalesGeneralesNifc16 = reservasTotalesGeneralesNifc16;
    }

    public Integer getProbabilidadIncumplimientoMetodologiaInterna() {
        return probabilidadIncumplimientoMetodologiaInterna;
    }

    public void setProbabilidadIncumplimientoMetodologiaInterna(Integer probabilidadIncumplimientoMetodologiaInterna) {
        this.probabilidadIncumplimientoMetodologiaInterna = probabilidadIncumplimientoMetodologiaInterna;
    }

    public Integer getSeveridadPerdidaMetodologia() {
        return severidadPerdidaMetodologia;
    }

    public void setSeveridadPerdidaMetodologia(Integer severidadPerdidaMetodologia) {
        this.severidadPerdidaMetodologia = severidadPerdidaMetodologia;
    }

    public Integer getExposicionIncumplimientoMetodologia() {
        return exposicionIncumplimientoMetodologia;
    }

    public void setExposicionIncumplimientoMetodologia(Integer exposicionIncumplimientoMetodologia) {
        this.exposicionIncumplimientoMetodologia = exposicionIncumplimientoMetodologia;
    }

    public Integer getRequerimientoCapital() {
        return requerimientoCapital;
    }

    public void setRequerimientoCapital(Integer requerimientoCapital) {
        this.requerimientoCapital = requerimientoCapital;
    }

    public Integer getReservasAdicionales() {
        return reservasAdicionales;
    }

    public void setReservasAdicionales(Integer reservasAdicionales) {
        this.reservasAdicionales = reservasAdicionales;
    }

    public Integer getVisualizacionDescargaCorreo() {
        return visualizacionDescargaCorreo;
    }

    public void setVisualizacionDescargaCorreo(Integer visualizacionDescargaCorreo) {
        this.visualizacionDescargaCorreo = visualizacionDescargaCorreo;
    }

    public Integer getVisualizacionDescargaAplicacion() {
        return visualizacionDescargaAplicacion;
    }

    public void setVisualizacionDescargaAplicacion(Integer visualizacionDescargaAplicacion) {
        this.visualizacionDescargaAplicacion = visualizacionDescargaAplicacion;
    }

    public Integer getVisualizacionSitioWeb() {
        return visualizacionSitioWeb;
    }

    public void setVisualizacionSitioWeb(Integer visualizacionSitioWeb) {
        this.visualizacionSitioWeb = visualizacionSitioWeb;
    }

    public BigDecimal getMontoExigidoPorComisiones() {
        return montoExigidoPorComisiones;
    }

    public void setMontoExigidoPorComisiones(BigDecimal montoExigidoPorComisiones) {
        this.montoExigidoPorComisiones = montoExigidoPorComisiones;
    }

    public BigDecimal getMontoExigidoFaltaPago() {
        return montoExigidoFaltaPago;
    }

    public void setMontoExigidoFaltaPago(BigDecimal montoExigidoFaltaPago) {
        this.montoExigidoFaltaPago = montoExigidoFaltaPago;
    }
}
