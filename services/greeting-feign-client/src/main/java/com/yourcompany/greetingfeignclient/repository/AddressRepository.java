package com.yourcompany.greetingfeignclient.repository;

import com.yourcompany.greetingfeignclient.entity.Address;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;

@Repository
public interface AddressRepository extends JpaRepository<Address, Long> {
    List<Address> findByPersonIdIn(Collection<Long> personIds);
}
