package com.yourcompany.greetingfeignclient.dto;

import com.yourcompany.greetingfeignclient.entity.Address;
import jakarta.validation.constraints.Size;

public record AddressRequest(
        @Size(max = 200) String street,
        @Size(max = 50) String apartment,
        @Size(max = 100) String city,
        @Size(max = 100) String state,
        @Size(max = 10) String zip
) {
    public Address toEntity() {
        Address address = new Address();
        address.setStreet(street);
        address.setApartment(apartment);
        address.setCity(city);
        address.setState(state);
        address.setZip(zip);
        return address;
    }
}
