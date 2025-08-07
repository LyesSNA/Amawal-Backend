package com.snaoui.Amawal.dto;

import com.snaoui.Amawal.models.Author;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@Builder
public class AuthorDto {

    @NotNull    (message = "prénom null")
    @NotEmpty   (message = "prénom vide")
    @NotBlank   (message = "prénom vide")
    private String firstName;

    @NotNull    (message = "nom null")
    @NotEmpty   (message = "nom vide")
    @NotBlank   (message = "nom vide")
    private String lastName;

    @NotNull    (message = "email null")
    @NotEmpty   (message = "email vide")
    @NotBlank   (message = "email vide")
    @Email      (message = "email non valide")
    private String email;

    private String function;

    private String region;

    @Size(min = 7, max = 30)
    private String password;

    public static Author toEntity(AuthorDto authorDto) {
        return Author.builder()
                .firstName(authorDto.getFirstName())
                .lastName(authorDto.getLastName())
                .email(authorDto.getEmail())
                .function(authorDto.getFunction())
                .region(authorDto.getRegion())
                .build();
    }

    public static AuthorDto toDto(Author author) {
        return AuthorDto.builder()
                .firstName(author.getFirstName())
                .lastName(author.getLastName())
                .email(author.getEmail())
                .function(author.getFunction())
                .region(author.getRegion())
                .build();
    }
}
