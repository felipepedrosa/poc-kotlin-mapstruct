package dev.felipepedrosa.poc_kotlin_mapstruct

import org.mapstruct.Mapper
import org.mapstruct.Mapping
import org.mapstruct.Mappings

@Mapper
// When using spring-boot-starter-mapstruct, you can use @Mapper(componentModel = "spring") to enable Spring dependency injection
interface PersonMapper {
    @Mappings(
        Mapping(target = "birthDate", dateFormat = "dd/MM/yyyy"),
        Mapping(target = "name", expression = "java(person.getFirstName() + \" \" + person.getLastName())"),
        Mapping(
            target = "age",
            expression = "java(java.time.Period.between(person.getBirthDate(), java.time.LocalDate.now()).getYears())"
        )
    )
    fun personToDTO(person: Person): PersonDTO
}
