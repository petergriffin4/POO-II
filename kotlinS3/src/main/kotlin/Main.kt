package org.example

import java.time.ZonedDateTime

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    //println("El calculo de los numeros es: ${calcular(a = 10, b = 5, op = "*")}")
    //validarCadena()
    //leerCadena1()
    //leerCadena2()
    listarEstudiante()
}
fun calcular (a: Int, b: Int, op: String): Int {
    return when (op) {
        "+" -> a + b
        "-" -> a - b
        "*" -> a * b
        "/" -> {if (b == 0) 0
        else (b - a) / 2}
        else -> 0
    }
}

fun crearMenu(){
    var option = 0
    while(option != 4){
        println("1. Saludar")
        println("2. Mostrar la hora")
        println("3. Mostrar Mensaje")
        option = readln().trim().toInt()
        when(option){
            1 -> println("Hola Usuario!")
            2 -> println("La hora es : ${ZonedDateTime.now()}")
            3 -> println("Puede Continuar")
        }
    }
}

fun validarCadena(){
    println("Ingrese un texto")
    val texto = readln()

    val tieneLetra = texto.any{it.isLetter()}
    val tieneNumero = texto.any{it.isDigit()}

    if (tieneLetra && !tieneNumero){
        println("Cumple con las reglas, solo letras")
    }
    else{
        println("No cumple con las reglas")
    }
}

fun leerCadena1() {
    println("Ingrese un texto")
    val texto = readln()
    println("Caracteres enviados")
    for (c in texto){
        println(c)
    }
}

fun leerCadena2() {
    println("Ingrese un texto")
    val texto = readln()
    println("Caracteres enviados")
    texto.forEachIndexed{index, c->println("Posicion $index -> $c")}
}

fun listarEstudiante(){
    val nombres = mutableListOf("Kevin", "Ana", "Kimberly", "Alyson", "Kristel")
    nombres.add("Ariana")
    nombres.add("Sofia")
    for (nombre in nombres){
        println(nombre)
    }
}