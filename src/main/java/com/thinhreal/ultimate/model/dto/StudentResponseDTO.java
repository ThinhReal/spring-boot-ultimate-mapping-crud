package com.thinhreal.ultimate.model.dto;

import lombok.*;
@AllArgsConstructor
@NoArgsConstructor
@Data
public class StudentResponseDTO {
    private Long id;

    //mapping: concatenate: firstName + lastName
    private String fullName;

    private String email;

    // Mapping: Object + Property
    private String addressCity;
    private String addressStreet;
    private String addressDistrict;

    // CHÚ Ý: Do not have internalNote here
}
