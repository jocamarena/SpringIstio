package com.yourcompany.greetingfeignclient.dto;

import com.yourcompany.greetingfeignclient.entity.Person;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record PersonRequest(
        @NotNull @Size(max = 100) String firstName,
        @Size(max = 100) String middleName,
        @NotNull @Size(max = 100) String lastName,
        LocalDate dateOfBirth
) {
    public Person toEntity() {
        Person person = new Person();
        person.setFirstName(firstName);
        person.setMiddleName(middleName);
        person.setLastName(lastName);
        person.setDateOfBirth(dateOfBirth);
        return person;
    }
}
