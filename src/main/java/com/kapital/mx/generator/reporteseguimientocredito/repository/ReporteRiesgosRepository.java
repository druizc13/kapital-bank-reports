package com.kapital.mx.generator.reporteseguimientocredito.repository;

import com.kapital.mx.generator.reporteseguimientocredito.dto.ReporteRiesgosInterface;
import com.kapital.mx.generator.reporteseguimientocredito.entity.FactAccount;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReporteRiesgosRepository extends JpaRepository<FactAccount, Long> {

    @Query(value = """
        select 
            fa.card_account_id as folioCredito,
            fa.customer_id as folioCliente,
            fa.product_id as idProducto,
            max(fl.disbursed_dt) as fechaOriginacionCredito,
            max(fl.disbursed_dt) as fechaReestructuraInscripcion,
            max(fp.payment_dt) as fechaFinReestructura,
            0 as estadoCuentaPapel,
            fa.days_on_default as etapasDeterioroCredito, 
            60 as tipoReestructuraPrograma, 
            '' as medioAdquisicionCredito,
            0 as quitasCondonaciones,
            ta.tasa_anual as tasaInteresAnual, 
            cl.amount as limiteCreditoInicioPeriodo,
            cl.amount as limiteCreditoFechaCorte,
            cl.amount as limiteCreditoFechaCalculoReservas,
            pp.pay_off_amount as saldoTotalInicioPeriodo,
            pp.pay_off_amount as saldoTotalCreditoFechaCorte,
            0 as saldoTotalPromociones,
            0 as saldoTotalCargos,
            fa.total_debt_amount as saldoContableCredito,
            '' as importeMensualLineaRevolventeInicioPeriodo,
            '' as importeMensualPromocionesSinIntereses,
            '' as importeMensualPromocionesConIntereses,
            '' as importeMensualLineaRevolventeFechaCorte,
            '' as importeMensualPromocionesSinInteresesFechaCorte,
            '' as importeMensualPromocionesConInteresesFechaCorte,
            '' as interesOrdinarios, 
            '' as interesesOrdinariosLineaRevolvente,
            '' as interesesOrdinariosPromocionesInterese,
            '' as pagoExigidoPromocionesMesesSinIntereses,        
            fa.minimum_payment_amount as pagoExigidoCargosPromociones,
            pp.amount as pagoMinimoInicioPeriodo,
            pp.pay_off_amount as pagoNoGenerarInteresesInicioPeriodo, 
            pp.amount as pagoMinimoCorte,
            pp.pay_off_amount as pagoNoGenerarInteresesCorte,
            fa.minimum_payment_amount as pagoRealizadoPeriodoInmediato,
            '' as pagoRealizadoCorte,
            pd.capital_amount as pagoRealizadoConceptoCapital,
            pd.interest_amount as pagoRealizadoConceptoInteres, 
            pd.cost_amount as pagoRealizadoConceptoComisiones,
            pd.collection_cost_amount as pagoRealizadoConceptoComisionesFaltaPago,
            '' as pagoRealizadoOtrosConceptos,
            '' as cat,
            0 as indicadorCreditoCat,
            0 as metodologiaCalculoReservas,
            fl.loan_status as situacionCredito, 
            4 as indicadorConsultaSic,
            0 as numeroMesesUltimaConsultaSic, 
            0 as segmentoRiesgo,
            1 as indicadorGarantia,
            0 as relacionAcreditadoInstitucion,
            pp.expected_at as mesesAtrasoPagoCorte,
            pp.amount as montoPagarInstitucion,
            pp.amount as montoPagarSociedades,
            dc.created_dt as antiguedadPersonaAcreditada,
            0 as mesesTranscurridosAtraso,
            fa.created_dt as mesesAperturaCuenta, 
            0 as plazoRemanente,
            0 as gVeces,
            pp.status as act,
            pp.status as hist,
            0 as cambioEtapa, 
            ir.rate as tasaInteresAnualCobrada,
            0 as probabilidadIncumplimientoPersonaAcreditada,
            0 as severidadPerdida,
            0 as exposicionIncumplimiento,
            0 as reservasMetodologia12meses,
            0 as reservasMetodologiaVidaCompleta,
            0 as reservasTotalesGenerales,
            0 as etapaDeterioroMetodologia,
            0 as factorConversionCredito,
            0 as tasaDescuentoMetodologia,
            0 as tasaInteresMetodologia,
            0 as tasaPrepagoAnual,
            0 as probabilidadIncumplimiento,
            0 as severidadPerdidaMetodologiaNifc16,
            0 as exposicionIncumplimientoMetodologiaNifc16,
            0 as reservasMetodologiaNifc1612meses,
            0 as reservasMetodologiaNifc16HorizonteVida,
            0 as reservasTotalesGeneralesNifc16,
            0 as probabilidadIncumplimientoMetodologiaInterna,
            0 as severidadPerdidaMetodologia,
            0 as exposicionIncumplimientoMetodologia,
            0 as requerimientoCapital,
            0 as reservasAdicionales,
            0 as visualizacionDescargaCorreo,
            0 as visualizacionDescargaAplicacion,
            0 as visualizacionSitioWeb,
            fa.minimum_payment_amount as montoExigidoPorComisiones,
            tp.default_interest_amount as montoExigidoFaltaPago
        from fact_account fa
        left join fact_loans fl 
            on fa.card_account_id = fl.card_account_id 
        left join fact_payments fp 
            on fa.card_account_id = fp.card_account_id
        left join tasa_anual ta
            on fa.card_account_id COLLATE utf8mb4_unicode_ci = ta.account_id
        left join credit_line cl
            on fa.ide = cl.fact_account_id
        left join payment_promise_group pp
            on fa.ide = pp.fact_account_id
        left join payment_details pd
            on fa.ide = pd.ide
        left join dim_customer dc 
            on fa.ide = dc.id
        left join interest_rate ir
            on fa.ide = ir.fact_account_id 
        left join tax_payment_details tp
            on fa.ide = tp.ide 
        group by 
            fa.card_account_id,
            fa.customer_id,
            fa.product_id,
            fa.days_on_default
        """, nativeQuery = true)

    List<ReporteRiesgosInterface> obtenerReporteReservas();

}