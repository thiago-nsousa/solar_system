package br.com.trybe.solarsystem.data

import br.com.trybe.solarsystem.domain.Planet

object SolarSystemDataBase {
    private val planets = listOf(
        Planet(
            1,
            "Mercúrio",
            "Mercúrio é o menor planeta do Sistema Solar"
        ),
        Planet(
            2,
            "Vênus",
            "Vênus é o segundo planeta do Sistema Solar"
        ),
        Planet(
            3,
            "Terra",
            "Terra é o terceiro planeta mais próximo do Sol"
        ),
        Planet(
            4,
            "Marte",
            "Marte é o quarto planeta a partir do Sol"
        ),
        Planet(
            5,
            "Júpiter",
            "Júpiter é o maior planeta do Sistema Solar"
        ),
        Planet(
            6,
            "Saturno",
            "Júpiter é o sexto planeta a partir do Sol"
        ),
        Planet(
            7,
            "Urano",
            "Urano é o sétimo planeta a partir do Sol"
        )
    )

    fun getPlanets() = planets
    fun getPlanetById(id: Int): Planet? {
        return planets.find { it.id == id }
    }
}