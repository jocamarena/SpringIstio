package com.yourcompany.greetingfeignclient.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

@Getter
@Setter
@Entity
@Table(name = "ADDRESS", schema = "SPRING_MEMORIES")
public class Address {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID", nullable = false)
    private Long id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @OnDelete(action = OnDeleteAction.RESTRICT)
    @JoinColumn(name = "PERSON_ID", nullable = false)
    private Person person;

    @Size(max = 200)
    @Column(name = "STREET", length = 200)
    private String street;

    @Size(max = 50)
    @Column(name = "APARTMENT", length = 50)
    private String apartment;

    @Size(max = 100)
    @Column(name = "CITY", length = 100)
    private String city;

    @Size(max = 100)
    @Column(name = "STATE", length = 100)
    private String state;

    @Size(max = 10)
    @Column(name = "ZIP", length = 10)
    private String zip;


}