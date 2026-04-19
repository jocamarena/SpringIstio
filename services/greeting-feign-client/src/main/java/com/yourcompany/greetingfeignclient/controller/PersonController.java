package com.yourcompany.greetingfeignclient.controller;

import com.yourcompany.greetingfeignclient.dto.AddressRequest;
import com.yourcompany.greetingfeignclient.dto.AddressResponse;
import com.yourcompany.greetingfeignclient.dto.PersonRequest;
import com.yourcompany.greetingfeignclient.dto.PersonResponse;
import com.yourcompany.greetingfeignclient.service.PersonService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/persons")
public class PersonController {
    private final PersonService personService;

    public PersonController(PersonService personService) {
        this.personService = personService;
    }

    @PostMapping
    public ResponseEntity<PersonResponse> createPerson(@RequestBody @Valid PersonRequest request) {
        PersonResponse personResponse = personService.createPerson(request.toEntity());
        return ResponseEntity.ok(personResponse);
    }

    @GetMapping
    public List<PersonResponse> getAllPersons() {
        return personService.getAllPersonsWithAddresses();
    }

    @PutMapping("/{personId}")
    public ResponseEntity<PersonResponse> updatePerson(
            @PathVariable("personId") Long personId,
            @RequestBody @Valid PersonRequest request) {
        PersonResponse personResponse = personService.updatePerson(personId, request);
        return ResponseEntity.ok(personResponse);
    }

    @PostMapping("/{personId}/addresses")
    public ResponseEntity<AddressResponse> addAddress(
            @PathVariable("personId") Long personId,
            @RequestBody @Valid AddressRequest request) {
        AddressResponse addressResponse = personService.addAddressToPerson(personId, request);
        return ResponseEntity.ok(addressResponse);
    }

    @PutMapping("/{personId}/addresses/{addressId}")
    public ResponseEntity<AddressResponse> updateAddress(
            @PathVariable("personId") Long personId,
            @PathVariable("addressId") Long addressId,
            @RequestBody @Valid AddressRequest request) {
        AddressResponse addressResponse = personService.updateAddress(personId, addressId, request);
        return ResponseEntity.ok(addressResponse);
    }
}
