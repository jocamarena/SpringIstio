package com.yourcompany.greetingfeignclient.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "PERSON", schema = "SPRING_MEMORIES")
public class Person {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID", nullable = false)
    private Long id;

    @Size(max = 100)
    @NotNull
    @Column(name = "FIRST_NAME", nullable = false, length = 100)
    private String firstName;

    @Size(max = 100)
    @Column(name = "MIDDLE_NAME", length = 100)
    private String middleName;

    @Size(max = 100)
    @NotNull
    @Column(name = "LAST_NAME", nullable = false, length = 100)
    private String lastName;

    @Column(name = "DATE_OF_BIRTH")
    private LocalDate dateOfBirth;


}