package com.snaoui.Amawal.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.Date;
import java.util.List;

@Entity
@Data
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
public class Category extends AbstractEntity{

    private String category;

    @ManyToOne
    @JoinColumn(name="authorId")
    private Author author;

    @OneToMany(mappedBy = "category")
    private List<Word> words;

}
