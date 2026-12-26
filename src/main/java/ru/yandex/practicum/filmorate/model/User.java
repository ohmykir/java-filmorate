package ru.yandex.practicum.filmorate.model;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDate;

@Data
public class User {

    @NotNull
    private int id;

    @NotBlank
    @Email
    private String email;

    @NotBlank
    @Pattern(regexp = "\\S+", message = "login must not have space")
    private String login;

    private String name;

    @NotNull
    @PastOrPresent
    private LocalDate birthday;
}