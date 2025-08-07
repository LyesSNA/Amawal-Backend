package com.snaoui.Amawal.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.experimental.SuperBuilder;

import java.util.List;

@Entity
@Data
@SuperBuilder
@AllArgsConstructor
@ToString
@NoArgsConstructor
public class Role {

    @Id
    @GeneratedValue
    private Integer id;

    private String name;

    @ToString.Exclude
    @OneToMany(mappedBy = "role")
    private List<Author> authors;

}
