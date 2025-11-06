package org.example.leerDeJson

import kotlinx.serialization.*
import kotlinx.serialization.json.*
import org.knowm.xchart.SwingWrapper
import org.knowm.xchart.XYChartBuilder
import org.knowm.xchart.style.markers.SeriesMarkers
@Serializable
data class DatosJson(
    val x: Double,
    val y: Double
)

fun main() {
    // 1. Leer archivo JSON con lector
    val lector = Json

    // 2. Lees el recurso (igual que en la otra)
    val inputStream = DatosJson::class.java.classLoader.getResourceAsStream("data/data.json")
        ?: error("No se encontró el archivo")

// 3. Lees el texto y lo parseas
    val jsonString = inputStream.bufferedReader().use { it.readText() }
    val datos: List<DatosJson> = lector.decodeFromString(jsonString)

    // Separar X e Y
    val x = datos.map { it.x }
    val y = datos.map { it.y }

    // Crear gráfico
    val chart = XYChartBuilder()
        .width(800).height(600)
        .title("Gráfico de Puntos (X vs Y)")
        .xAxisTitle("Eje X").yAxisTitle("Eje Y")
        .build()


    chart.addSeries("Datos del JSON", x, y).marker = SeriesMarkers.CIRCLE

    //quitar las lineas y dejar solo los puntos

    //chart.styler.defaultSeriesRenderStyle = org.knowm.xchart.XYSeries.XYSeriesRenderStyle.Scatter

    // Mostrar el gráfico
    SwingWrapper(chart).displayChart()
}
