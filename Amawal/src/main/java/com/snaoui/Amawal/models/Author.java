package com.snaoui.Amawal.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.experimental.SuperBuilder;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.Collections;
import java.util.List;

@Entity
@Data
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Table(name = "Author",
        uniqueConstraints = @UniqueConstraint(columnNames = {"firstName", "lastName", "email"}))
public class Author extends AbstractEntity implements UserDetails {

    @Column(name = "firstName", nullable = false)
    private String firstName;

    @Column(name = "lastName", nullable = false)
    private String lastName;

    @Column(name = "mail", nullable = false, unique = true)
     private String email;

    private String function;

    private String region;

    private String password;

    @OneToMany(mappedBy = "author")
    private List<Translation> translations;

    @OneToMany(mappedBy = "author")
    private List<Category> categories;

    @OneToMany(mappedBy = "author")
    private List<Word> words;

    @ToString.Exclude
    @ManyToOne
    @JoinColumn(name="roleId")
    private Role role;


    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return Collections.singletonList(new SimpleGrantedAuthority(role.getName()));
    }
    @Override
    public String getPassword() {
        return password;
    }

    @Override
    public String getUsername() {
        return "";
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return this.getIsValidated();
    }

}
