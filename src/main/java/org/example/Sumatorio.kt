package org.example

class Sumatorio {
}
fun main() {
    // 1. Almacenar los datos de la tabla
    val x = listOf(
        5.0, 10.0, 15.0, 20.0, 25.0,
        5.0, 10.0, 15.0, 20.0, 25.0,
        5.0, 10.0, 15.0, 20.0, 25.0
    )


    val y = listOf(
        9.6, 20.1, 29.9, 39.1, 50.0,
        9.6, 19.4, 29.7, 40.3, 49.9,
        10.7, 21.3, 30.7, 41.8, 51.2
    )

    // 2. Calcular n
    val n = x.size.toDouble()

    // 3. Calcular las sumatorias
    val sumX = x.sum()
    val sumY = y.sum()
    val sumX2 = x.sumOf { it * it }
    var sumaXY =0.0


    //suma de productos
    for (i in x.indices){
        sumaXY = sumaXY + x[i] * y[i]
    }

    //pendiente m
    // Calculamos el numerador y el denominador por separado
    // Numerador: (n * Σxy) - (Σx * Σy)
    val numeradorM = (n * sumaXY) - (sumX * sumY)

    // Denominador: (n * Σx²) - (Σx)²
    // (sumX * sumX) es lo mismo que sumX.pow(2)
    val denominadorM = (n * sumX2) - (sumX * sumX)

    // Ahora la pendiente m es una simple división
    val m = numeradorM / denominadorM

    // interseccion b
    val b = (sumY - m * sumX) / n

    println("Sumatorio de X = $sumX")
    println("Sumatorio de Y = " + sumY)
    println("Sumatorio de X2 = " + sumX2)
    println("Sumatorio de XY = " + sumaXY)
    println("")
    println("Valor de numero de elementos (n)  = " + n)
    println("Valor de la pendiente m = $m")
    println("Valor de la interseccion b = $b")


    //calculo cuando x = 28

    val predictX28 = 28.0

    val predictY = (m * predictX28) + b
    println("\n Calculo para x = 28")
    println("La variable Y vale: $predictY")


    //calcular valor de y = 56.4626
    println("\n Calculo inverso")
    val sabemosY = 56.462666666666685


    val predictX = (sabemosY - b) / m


    println("El valor de X es: $predictX")
}

