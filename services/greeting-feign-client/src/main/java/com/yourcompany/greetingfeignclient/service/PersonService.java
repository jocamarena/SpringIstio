package com.yourcompany.greetingfeignclient.service;

import com.yourcompany.greetingfeignclient.dto.AddressRequest;
import com.yourcompany.greetingfeignclient.dto.AddressResponse;
import com.yourcompany.greetingfeignclient.dto.PersonRequest;
import com.yourcompany.greetingfeignclient.dto.PersonResponse;
import com.yourcompany.greetingfeignclient.entity.Address;
import com.yourcompany.greetingfeignclient.entity.Person;
import com.yourcompany.greetingfeignclient.repository.AddressRepository;
import com.yourcompany.greetingfeignclient.repository.PersonRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PersonService {

    private final PersonRepository personRepository;
    private final AddressRepository addressRepository;

    @Transactional
    public PersonResponse createPerson(Person person) {
        Person saved = personRepository.save(person);
        return PersonResponse.from(saved, List.of());
    }

    @Transactional(readOnly = true)
    public Person getPerson(Long id) {
        return personRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Person not found: " + id));
    }

    @Transactional
    public AddressResponse addAddressToPerson(Long personId, AddressRequest request) {
        Person person = getPerson(personId);
        Address address = request.toEntity();
        address.setPerson(person);
        Address saved = addressRepository.save(address);
        return AddressResponse.from(saved);
    }

    @Transactional
    public PersonResponse updatePerson(Long personId, PersonRequest request) {
        Person person = getPerson(personId);
        person.setFirstName(request.firstName());
        person.setMiddleName(request.middleName());
        person.setLastName(request.lastName());
        person.setDateOfBirth(request.dateOfBirth());
        Person saved = personRepository.save(person);
        List<Address> addresses = addressRepository.findByPersonIdIn(List.of(personId));
        return PersonResponse.from(saved, addresses);
    }

    @Transactional
    public AddressResponse updateAddress(Long personId, Long addressId, AddressRequest request) {
        Person person = getPerson(personId);
        Address address = addressRepository.findById(addressId)
                .orElseThrow(() -> new EntityNotFoundException("Address not found: " + addressId));
        if (!address.getPerson().getId().equals(person.getId())) {
            throw new EntityNotFoundException("Address " + addressId + " does not belong to person " + personId);
        }
        address.setStreet(request.street());
        address.setApartment(request.apartment());
        address.setCity(request.city());
        address.setState(request.state());
        address.setZip(request.zip());
        Address saved = addressRepository.save(address);
        return AddressResponse.from(saved);
    }

    @Transactional(readOnly = true)
    public List<PersonResponse> getAllPersonsWithAddresses() {
        List<Person> persons = personRepository.findAll();
        if (persons.isEmpty()) {
            return List.of();
        }
        List<Long> personIds = persons.stream().map(Person::getId).toList();
        Map<Long, List<Address>> addressesByPersonId = addressRepository.findByPersonIdIn(personIds)
                .stream()
                .collect(Collectors.groupingBy(address -> address.getPerson().getId()));
        return persons.stream()
                .map(person -> PersonResponse.from(
                        person,
                        addressesByPersonId.getOrDefault(person.getId(), List.of())))
                .toList();
    }
}
