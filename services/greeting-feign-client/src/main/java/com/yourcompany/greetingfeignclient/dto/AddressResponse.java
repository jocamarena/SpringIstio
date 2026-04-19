package com.yourcompany.greetingfeignclient.dto;

import com.yourcompany.greetingfeignclient.entity.Address;

public record AddressResponse(
        Long id,
        String street,
        String apartment,
        String city,
        String state,
        String zip
) {
    public static AddressResponse from(Address address) {
        return new AddressResponse(
                address.getId(),
                address.getStreet(),
                address.getApartment(),
                address.getCity(),
                address.getState(),
                address.getZip()
        );
    }
}
