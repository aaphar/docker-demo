package com.lessons.lesson13.model;

import com.lessons.lesson13.validator.ValidPhoneNumber;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class ProfileRequest {

    // custom validator -> +994 ile baslasin, 12 reqemli olsun
    @ValidPhoneNumber
    private String phoneNumber;

    @NotBlank(message = "Address must not be blank")
    private String address;
}
