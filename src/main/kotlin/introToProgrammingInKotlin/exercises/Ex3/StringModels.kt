package com.github.moisesmarq.introToProgrammingInKotlin.exercises.Ex3

fun main(){

    /***
     * Este programa informa os usuários sobre a próxima promoção de um determinado item.
     * Ele tem um modelo de string, que depende da variável discountPercentage para o desconto percentual
     * e da variável item para o item à venda.
     * No entanto, há erros de compilação no código.
     *
     * val discountPercentage: Int = 0
     * val offer: String = ""
     * val item = "Google Chromecast"
     * discountPercentage = 20
     * offer = "Sale - Up to $discountPercentage% discount on $item! Hurry up!
     *
     * println(offer)
     */

    var discountPercentage: Int = 0
    var offer: String = ""
    val item = "Google Chromecast"
    discountPercentage = 20
    offer = "Sale - Up to $discountPercentage% discount on $item! Hurry up!"

    println(offer)
}