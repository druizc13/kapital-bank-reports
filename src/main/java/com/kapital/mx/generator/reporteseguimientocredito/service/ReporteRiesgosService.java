package com.kapital.mx.generator.reporteseguimientocredito.service;

import com.kapital.mx.generator.reporteseguimientocredito.dto.ReporteRiesgosDTO;
import com.kapital.mx.generator.reporteseguimientocredito.dto.ReporteRiesgosInterface;
import com.kapital.mx.generator.reporteseguimientocredito.repository.ReporteRiesgosRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ReporteRiesgosService {

    private final ReporteRiesgosRepository repository;

    @Autowired
    public ReporteRiesgosService(ReporteRiesgosRepository repository) {
        this.repository = repository;
    }

    public List<ReporteRiesgosDTO> obtenerReporteRiesgos(){

        System.out.println("Ejecutando consulta de reporte riesgos...");

        List<ReporteRiesgosInterface> resultados = repository.obtenerReporteReservas();

        System.out.println("Registros obtenidos de la BD: " + resultados.size());

        return resultados
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    private ReporteRiesgosDTO convertToDTO(ReporteRiesgosInterface rp) {

        ReporteRiesgosDTO dto = new ReporteRiesgosDTO();

        dto.setFolioCredito(rp.getFolioCredito());
        dto.setFolioCliente(rp.getFolioCliente());
        dto.setIdProducto(rp.getIdProducto());

        dto.setFechaOriginacionCredito(rp.getFechaOriginacionCredito());
        dto.setFechaReestructuraInscripcion(rp.getFechaReestructuraInscripcion());
        dto.setFechaFinReestructura(rp.getFechaFinReestructura());

        dto.setEstadoCuentaPapel(rp.getEstadoCuentaPapel());
        dto.setEtapasDeterioroCredito(rp.getEtapasDeterioroCredito());
        dto.setTipoReestructuraPrograma(rp.getTipoReestructuraPrograma());
        dto.setMedioAdquisicionCredito(rp.getMedioAdquisicionCredito());
        dto.setQuitasCondonaciones(rp.getQuitasCondonaciones());

        dto.setTasaInteresAnual(rp.getTasaInteresAnual());

        dto.setLimiteCreditoInicioPeriodo(rp.getLimiteCreditoInicioPeriodo());
        dto.setLimiteCreditoFechaCorte(rp.getLimiteCreditoFechaCorte());
        dto.setLimiteCreditoFechaCalculoReservas(rp.getLimiteCreditoFechaCalculoReservas());

        dto.setSaldoTotalInicioPeriodo(rp.getSaldoTotalInicioPeriodo());
        dto.setSaldoTotalCreditoFechaCorte(rp.getSaldoTotalCreditoFechaCorte());
        dto.setSaldoTotalPromociones(rp.getSaldoTotalPromociones());
        dto.setSaldoTotalCargos(rp.getSaldoTotalCargos());
        dto.setSaldoContableCredito(rp.getSaldoContableCredito());

        dto.setImporteMensualLineaRevolventeInicioPeriodo(rp.getImporteMensualLineaRevolventeInicioPeriodo());
        dto.setImporteMensualPromocionesSinIntereses(rp.getImporteMensualPromocionesSinIntereses());
        dto.setImporteMensualPromocionesConIntereses(rp.getImporteMensualPromocionesConIntereses());
        dto.setImporteMensualLineaRevolventeFechaCorte(rp.getImporteMensualLineaRevolventeFechaCorte());
        dto.setImporteMensualPromocionesSinInteresesFechaCorte(rp.getImporteMensualPromocionesSinInteresesFechaCorte());
        dto.setImporteMensualPromocionesConInteresesFechaCorte(rp.getImporteMensualPromocionesConInteresesFechaCorte());

        dto.setInteresOrdinarios(rp.getInteresOrdinarios());
        dto.setInteresesOrdinariosLineaRevolvente(rp.getInteresesOrdinariosLineaRevolvente());
        dto.setInteresesOrdinariosPromocionesIntereses(rp.getInteresesOrdinariosPromocionesIntereses());

        dto.setPagoExigidoPromocionesMesesSinIntereses(rp.getPagoExigidoPromocionesMesesSinIntereses());
        dto.setPagoExigidoCargosPromociones(rp.getPagoExigidoCargosPromociones());
        dto.setPagoMinimoInicioPeriodo(rp.getPagoMinimoInicioPeriodo());
        dto.setPagoNoGenerarInteresesInicioPeriodo(rp.getPagoNoGenerarInteresesInicioPeriodo());
        dto.setPagoMinimoCorte(rp.getPagoMinimoCorte());
        dto.setPagoNoGenerarInteresesCorte(rp.getPagoNoGenerarInteresesCorte());

        dto.setPagoRealizadoPeriodoInmediato(rp.getPagoRealizadoPeriodoInmediato());
        dto.setPagoRealizadoCorte(rp.getPagoRealizadoCorte());

        dto.setPagoRealizadoConceptoCapital(rp.getPagoRealizadoConceptoCapital());
        dto.setPagoRealizadoConceptoInteres(rp.getPagoRealizadoConceptoInteres());
        dto.setPagoRealizadoConceptoComisiones(rp.getPagoRealizadoConceptoComisiones());
        dto.setPagoRealizadoConceptoComisionesFaltaPago(rp.getPagoRealizadoConceptoComisionesFaltaPago());
        dto.setPagoRealizadoOtrosConceptos(rp.getPagoRealizadoOtrosConceptos());

        dto.setCat(rp.getCat());
        dto.setIndicadorCreditoCat(rp.getIndicadorCreditoCat());
        dto.setMetodologiaCalculoReservas(rp.getMetodologiaCalculoReservas());

        dto.setSituacionCredito(rp.getSituacionCredito());

        dto.setIndicadorConsultaSic(rp.getIndicadorConsultaSic());
        dto.setNumeroMesesUltimaConsultaSic(rp.getNumeroMesesUltimaConsultaSic());
        dto.setSegmentoRiesgo(rp.getSegmentoRiesgo());
        dto.setIndicadorGarantia(rp.getIndicadorGarantia());
        dto.setRelacionAcreditadoInstitucion(rp.getRelacionAcreditadoInstitucion());

        dto.setMesesAtrasoPagoCorte(rp.getMesesAtrasoPagoCorte());
        dto.setMontoPagarInstitucion(rp.getMontoPagarInstitucion());
        dto.setMontoPagarSociedades(rp.getMontoPagarSociedades());

        dto.setAntiguedadPersonaAcreditada(rp.getAntiguedadPersonaAcreditada());
        dto.setMesesTranscurridosAtraso(rp.getMesesTranscurridosAtraso());
        dto.setMesesAperturaCuenta(rp.getMesesAperturaCuenta());

        dto.setPlazoRemanente(rp.getPlazoRemanente());
        dto.setGVeces(rp.getGVeces());

        dto.setAct(rp.getAct());
        dto.setHist(rp.getHist());
        dto.setCambioEtapa(rp.getCambioEtapa());

        dto.setTasaInteresAnualCobrada(rp.getTasaInteresAnualCobrada());

        dto.setProbabilidadIncumplimientoPersonaAcreditada(rp.getProbabilidadIncumplimientoPersonaAcreditada());
        dto.setSeveridadPerdida(rp.getSeveridadPerdida());
        dto.setExposicionIncumplimiento(rp.getExposicionIncumplimiento());
        dto.setReservasMetodologia12meses(rp.getReservasMetodologia12meses());
        dto.setReservasMetodologiaVidaCompleta(rp.getReservasMetodologiaVidaCompleta());
        dto.setReservasTotalesGenerales(rp.getReservasTotalesGenerales());
        dto.setEtapaDeterioroMetodologia(rp.getEtapaDeterioroMetodologia());
        dto.setFactorConversionCredito(rp.getFactorConversionCredito());
        dto.setTasaDescuentoMetodologia(rp.getTasaDescuentoMetodologia());
        dto.setTasaInteresMetodologia(rp.getTasaInteresMetodologia());
        dto.setTasaPrepagoAnual(rp.getTasaPrepagoAnual());

        dto.setProbabilidadIncumplimientoNifc16(rp.getProbabilidadIncumplimientoNifc16());
        dto.setSeveridadPerdidaMetodologiaNifc16(rp.getSeveridadPerdidaMetodologiaNifc16());
        dto.setExposicionIncumplimientoMetodologiaNifc16(rp.getExposicionIncumplimientoMetodologiaNifc16());
        dto.setReservasMetodologiaNifc1612meses(rp.getReservasMetodologiaNifc1612meses());
        dto.setReservasMetodologiaNifc16HorizonteVida(rp.getReservasMetodologiaNifc16HorizonteVida());
        dto.setReservasTotalesGeneralesNifc16(rp.getReservasTotalesGeneralesNifc16());

        dto.setProbabilidadIncumplimientoMetodologiaInterna(rp.getProbabilidadIncumplimientoMetodologiaInterna());
        dto.setSeveridadPerdidaMetodologia(rp.getSeveridadPerdidaMetodologia());
        dto.setExposicionIncumplimientoMetodologia(rp.getExposicionIncumplimientoMetodologia());
        dto.setRequerimientoCapital(rp.getRequerimientoCapital());
        dto.setReservasAdicionales(rp.getReservasAdicionales());

        dto.setVisualizacionDescargaCorreo(rp.getVisualizacionDescargaCorreo());
        dto.setVisualizacionDescargaAplicacion(rp.getVisualizacionDescargaAplicacion());
        dto.setVisualizacionSitioWeb(rp.getVisualizacionSitioWeb());

        dto.setMontoExigidoPorComisiones(rp.getMontoExigidoPorComisiones());
        dto.setMontoExigidoFaltaPago(rp.getMontoExigidoFaltaPago());

        return dto;
    }


}
