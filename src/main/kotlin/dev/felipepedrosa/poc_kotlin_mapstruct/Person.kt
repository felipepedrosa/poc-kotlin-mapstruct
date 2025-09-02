package dev.felipepedrosa.poc_kotlin_mapstruct

import java.time.LocalDate

data class Person(
    val id: Long,
    val firstName: String,
    val lastName: String,
    val birthDate: LocalDate
)
