package com.snaoui.Amawal.dao;

import com.snaoui.Amawal.models.Author;
import com.snaoui.Amawal.models.Translation;
import com.snaoui.Amawal.models.enums.Language;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TranslationRepository extends JpaRepository<Translation, Integer> {
    Optional<Translation> findFirstByLanguageAndWord(Language Language, String Word);

}
