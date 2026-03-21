package com.thinhreal.ultimate.model.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class StudentRequestDTO {
    @NotBlank(message = "Họ không được để trống")
    private String firstName;

    @NotBlank(message = "Tên không được để trống")
    private String lastName;

    @Email(message = "Email không đúng định dạng")
    @NotBlank(message = "Email là bắt buộc")
    private String email;

    @Size(max = 500, message = "Ghi chú không được quá 500 ký tự")
    private String internalNote;

    @NotBlank(message = "Thành phố là bắt buộc")
    private String city;

    private String street;
    private String district;
}