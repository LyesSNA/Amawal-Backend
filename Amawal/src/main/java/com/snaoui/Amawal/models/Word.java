package com.snaoui.Amawal.models;

import com.snaoui.Amawal.models.enums.GrammaticalType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.List;

@Entity
@Table(name="WORD")
@Data
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
public class Word extends AbstractEntity{

    private String orthography;

    private GrammaticalType grammaticalType;

    private String transcription;

    @ManyToOne
    @JoinColumn(name="categoryId")
    private Category category;

    @ManyToMany(mappedBy = "words", fetch = FetchType.EAGER)
    private List<Translation> translations;

    @ManyToOne
    @JoinColumn(name="authorId")
    private Author author;

    @OneToMany(mappedBy = "word")
    private List<Image> images;

}
