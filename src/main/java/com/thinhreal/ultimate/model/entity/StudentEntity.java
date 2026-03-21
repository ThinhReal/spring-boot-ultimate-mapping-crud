package com.thinhreal.ultimate.model.entity;

import com.thinhreal.ultimate.model.value.Address;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "students")
@Getter
//
@Setter
@NoArgsConstructor
public class StudentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String firstName;
    private String lastName;

    @Column(unique = true)
    private String email;

    private String internalNote; // Trường này sẽ bị "skip" ở Challenge 13

    @Embedded
    private Address address;

    public StudentEntity(String firstName, String lastName, String email, String internalNote, Address address) {
        if (firstName == null || firstName.isBlank()) throw new IllegalArgumentException("First name is required");
        if (lastName == null || lastName.isBlank()) throw new IllegalArgumentException("Last name is required");
        if (email == null || !email.contains("@")) throw new IllegalArgumentException("Invalid email");

        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.internalNote = internalNote;
        this.address = address;
    }
}