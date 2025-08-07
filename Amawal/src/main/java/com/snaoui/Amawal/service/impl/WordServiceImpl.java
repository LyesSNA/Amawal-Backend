package com.snaoui.Amawal.service.impl;

import com.snaoui.Amawal.ObjectsValidator;
import com.snaoui.Amawal.dao.AuthorRepository;
import com.snaoui.Amawal.dao.TranslationRepository;
import com.snaoui.Amawal.dao.WordRepository;
import com.snaoui.Amawal.dto.WordDto;
import com.snaoui.Amawal.models.Author;
import com.snaoui.Amawal.models.Translation;
import com.snaoui.Amawal.models.Word;
import com.snaoui.Amawal.service.WordService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class WordServiceImpl implements WordService {

    private final WordRepository repository;
    private final ObjectsValidator<WordDto> objectsValidator;
    private final AuthorRepository authorRepository;
    private final TranslationRepository translationRepository;


    @Override
    public Integer save(WordDto wordDto) {
        objectsValidator.validate(wordDto);
        Word word = WordDto.toEntity(wordDto);
        Author author = authorRepository.findByEmail(wordDto.getAuthor().getEmail()).orElseThrow(EntityNotFoundException::new);
        word.setAuthor(author);
        word.setCreatedAt(LocalDateTime.now());
        word.setUpdatedAt(LocalDateTime.now());
        addOrCreateTranslations(word, wordDto);
        return repository.save(word).getId();
    }

    private void addOrCreateTranslations(Word word, WordDto wordDto) {
        word.setTranslations(new ArrayList<>());
        wordDto.getTranslations().forEach(translationDto -> {
            translationRepository.findFirstByLanguageAndWord(translationDto.getLanguage(), translationDto.getWord())
                    .ifPresentOrElse(
                            foundTranslation -> {
                                if (foundTranslation.getWords() == null) {
                                    foundTranslation.setWords(new ArrayList<>());
                                }
                                // Avoid duplicates
                                if (!foundTranslation.getWords().contains(word)) {
                                    foundTranslation.getWords().add(word);
                                }
                                word.getTranslations().add(foundTranslation);
                                // Persist changes to owning side
                                translationRepository.save(foundTranslation);
                            },
                            () -> {
                                Translation newTranslation = Translation.builder()
                                        .word(translationDto.getWord())
                                        .language(translationDto.getLanguage())
                                        .createdAt(LocalDateTime.now())
                                        .updatedAt(LocalDateTime.now())
                                        .author(word.getAuthor())
                                        .words(new ArrayList<>())
                                        .build();
                                newTranslation.getWords().add(word);
                                word.getTranslations().add(translationRepository.save(newTranslation));
                            });
        });
    }

    @Override
    public List<WordDto> findAll() {
        List<Word> all = repository.findAll();
        return all.stream().map(WordDto::fromEntity).collect(Collectors.toList());
    }

    @Override
    public WordDto findById(Integer id) {
        return repository.findById(id)
                .map(WordDto::fromEntity)
                .orElseThrow(()-> new EntityNotFoundException("no wourd with id " + id + " found"));
    }

    @Override
    public void delete(Integer id) {

    }

    @Override
    public Integer validate(Integer id) {
        return null;
    }
}
