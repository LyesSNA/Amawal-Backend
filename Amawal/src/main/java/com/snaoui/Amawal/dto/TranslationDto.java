package com.snaoui.Amawal.dto;

import com.snaoui.Amawal.models.Translation;
import com.snaoui.Amawal.models.enums.Language;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.stream.Collectors;

@Getter
@Setter
@AllArgsConstructor
@Builder
public class TranslationDto {

    @NotNull
    @NotEmpty
    @NotBlank
    private Language language;

    @NotNull
    @NotEmpty
    @NotBlank
    private String word;

    public static Translation toEntity(TranslationDto translationDto) {
        return Translation.builder()
                .language(translationDto.getLanguage())
                .word(translationDto.getWord())
                .build();
    }

    public static TranslationDto toDto(Translation translation) {
        return TranslationDto.builder()
                .language(translation.getLanguage())
                .word(translation.getWord())
                .build();
    }

    public static List<TranslationDto> toDto(List<Translation> translations) {
        return translations.stream().map(TranslationDto::toDto).collect(Collectors.toList());
    }
}
