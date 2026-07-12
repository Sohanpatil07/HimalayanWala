package com.himalayanproject.dto;

import com.himalayanproject.enums.GenderEnum;
import com.himalayanproject.enums.UserStatus;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class UserResponse {
    private Long id;

    private String firstName;

    private String lastName;

    private String email;

    private String phoneNumber;

    private LocalDate dateOfBirth;

    private GenderEnum gender;

    private String profileImage;

    private UserStatus status;

    private Boolean active;

    private LocalDateTime CreatedAt;

    private LocalDateTime UpdatedAt;

}
