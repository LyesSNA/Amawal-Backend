package com.snaoui.Amawal.dto;

import com.snaoui.Amawal.models.Word;
import com.snaoui.Amawal.models.enums.GrammaticalType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@Builder
public class WordDto {

    @NotNull    (message = "orthographe null")
    @NotEmpty   (message = "orthographe vide")
    @NotBlank   (message = "orthographe vide")
    private String orthography;

    private GrammaticalType grammaticalType;

    private String transcription;

    private AuthorDto authorDto;

    private CategoryDto category;

    private List<TranslationDto> translations;

    private AuthorDto author;

    private List<Long> imagesIds;

    public static Word toEntity(WordDto wordDto) {
        return Word.builder()
                .orthography(wordDto.getOrthography())
                .grammaticalType(wordDto.getGrammaticalType())
                .transcription(wordDto.getTranscription())
                .build();
    }

    public static WordDto fromEntity(Word word) {
        return WordDto.builder()
                .orthography(word.getOrthography())
                .grammaticalType(word.getGrammaticalType())
                .transcription(word.getTranscription())
                .author(AuthorDto.builder().firstName(word.getAuthor().getFirstName()).lastName(word.getAuthor().getLastName()).build())
                .translations(TranslationDto.toDto(word.getTranslations()))
                .build();
    }

}
