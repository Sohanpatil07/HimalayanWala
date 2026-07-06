package com.himalayanproject.dto;

import com.himalayanproject.enums.GenderEnum;
import jakarta.validation.constraints.Pattern;

import java.time.LocalDate;

public class UpdateUserRequest {
    private String firstName;

    private String lastName;

    @Pattern(regexp = "^[6-9]\\d{9}$", message = "Invalid phone number")
    private String phoneNumber;

    private LocalDate dateOfBirth;

    private GenderEnum gender;

    private String profileImage;
}
