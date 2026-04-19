package com.yourcompany.greetingfeignclient.dto;

import com.yourcompany.greetingfeignclient.entity.Address;
import com.yourcompany.greetingfeignclient.entity.Person;

import java.time.LocalDate;
import java.util.List;

public record PersonResponse(
        Long id,
        String firstName,
        String middleName,
        String lastName,
        LocalDate dateOfBirth,
        List<AddressResponse> addresses
) {
    public static PersonResponse from(Person person, List<Address> addresses) {
        return new PersonResponse(
                person.getId(),
                person.getFirstName(),
                person.getMiddleName(),
                person.getLastName(),
                person.getDateOfBirth(),
                addresses.stream().map(AddressResponse::from).toList()
        );
    }
}
