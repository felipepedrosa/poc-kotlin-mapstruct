package dev.felipepedrosa.poc_kotlin_mapstruct

import org.mapstruct.factory.Mappers
import java.time.LocalDate

fun main() {
    Mappers.getMapper(PersonMapper::class.java)
        .run { personToDTO(Person(id = 1, firstName = "John", lastName = "Doe", LocalDate.now().minusYears(28))) }
        .run { println(this) }
}
