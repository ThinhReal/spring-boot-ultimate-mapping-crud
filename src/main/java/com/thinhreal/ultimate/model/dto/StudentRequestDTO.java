package com.thinhreal.ultimate.model.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class StudentRequestDTO {
    private String firstName;
    private String lastName;
    private String email;

    //
    private String internalNote;

    //
    private String street;
    private String city;
    private String district;
}
