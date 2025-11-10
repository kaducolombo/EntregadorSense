package com.entregadorsense
data class CalcConfig(
    val consumoKmPorLitro: Double = 10.0,
    val precoLitro: Double = 5.50,
    val custoParada: Double = 1.5,
    val tempoValorHora: Double = 20.0,
    val margemMinima: Double = 3.0,
    val margemPercentualMin: Double = 0.15
)
data class CalcInput(
    val distEntregadorRestauranteKm: Double,
    val distRestauranteClienteKm: Double,
    val numParadas: Int = 1,
    val tempoEstimadoMin: Int = 30,
    val valorOferta: Double
)
data class CalcResult(
    val distTotalKm: Double,
    val custoCombustivel: Double,
    val custoOperacional: Double,
    val receitaBruta: Double,
    val margem: Double,
    val margemPercentual: Double,
    val aceitar: Boolean
)
object Calculator {
    fun decide(input: CalcInput, cfg: CalcConfig): CalcResult {
        val distTotal = input.distEntregadorRestauranteKm + input.distRestauranteClienteKm
        val litros = distTotal / cfg.consumoKmPorLitro
        val custoCombustivel = litros * cfg.precoLitro
        val custoTempo = (input.tempoEstimadoMin / 60.0) * cfg.tempoValorHora
        val custoOperacional = custoCombustivel + cfg.custoParada * input.numParadas + custoTempo
        val margem = input.valorOferta - custoOperacional
        val margemPercentual = if (custoOperacional > 0) margem / custoOperacional else 0.0
        val aceitar = margem >= cfg.margemMinima && margemPercentual >= cfg.margemPercentualMin
        return CalcResult(distTotal, custoCombustivel, custoOperacional, input.valorOferta, margem, margemPercentual, aceitar)
    }
}
