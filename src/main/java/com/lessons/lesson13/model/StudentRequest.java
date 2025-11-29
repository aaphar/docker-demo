package com.lessons.lesson13.model;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class StudentRequest {

    @NotBlank(message = "Ad tələb olunur")
    private String name;

    @NotBlank(message = "Parol tələb olunur")
    private String password;

    @NotBlank(message = "Email tələb olunur")
    @Email(message = "Email düzgün formatda olmalıdır")
    private String email;

    @Valid
    private ProfileRequest profileRequest;

}
