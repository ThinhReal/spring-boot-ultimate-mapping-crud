package com.thinhreal.ultimate.model.value;

import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@Embeddable
public class Address {
    private String street;
    private String city;
    private String district;

    public Address(String street, String city, String district) {
        // Guard Clauses (Validation)
        if (street == null || street.isBlank()) throw new IllegalArgumentException("Street is required");
        if (city == null || city.isBlank()) throw new IllegalArgumentException("City is required");
        if (district == null || district.isBlank()) throw new IllegalArgumentException("District is required");

        this.street = street;
        this.city = city;
        this.district = district;
    }
}