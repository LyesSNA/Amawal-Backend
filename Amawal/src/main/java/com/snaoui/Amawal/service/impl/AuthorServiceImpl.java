package com.snaoui.Amawal.service.impl;

import com.snaoui.Amawal.ObjectsValidator;
import com.snaoui.Amawal.dao.AuthorRepository;
import com.snaoui.Amawal.dao.RoleRepository;
import com.snaoui.Amawal.dto.AuthenticationRequestDto;
import com.snaoui.Amawal.dto.AuthenticationResponse;
import com.snaoui.Amawal.dto.AuthorDto;
import com.snaoui.Amawal.models.Author;
import com.snaoui.Amawal.models.Role;
import com.snaoui.Amawal.service.AuthorService;
import com.snaoui.Amawal.utils.JwtUtils;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AuthorServiceImpl implements AuthorService {

    private final AuthorRepository repository;
    private final ObjectsValidator<AuthorDto> objectsValidator;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtils jwtUtils;
    private final AuthenticationManager authenticationManager;
    private final AuthorRepository authorRepository;
    private final RoleRepository roleRepository;

    @Override
    public Integer save(AuthorDto dto) {
        objectsValidator.validate(dto);
        Author author = AuthorDto.toEntity(dto);
        author.setCreatedAt(LocalDateTime.now());
        author.setUpdatedAt(LocalDateTime.now());
        author.setIsValidated(false);
        return repository.save(author).getId();
    }

    @Override
    public List<AuthorDto> findAll() {

        List<AuthorDto> collect = repository.findAll().stream().map(AuthorDto::toDto).collect(Collectors.toList());
        return collect;
    }

    @Override
    public AuthorDto findById(Integer id) {
        return null;
    }

    @Override
    public void delete(Integer id) {
        repository.deleteById(id);
    }

    @Override
    public Integer validate(Integer id) {
        Author author = repository.findById(id).orElseThrow();
        author.setUpdatedAt(LocalDateTime.now());
        author.setIsValidated(true);
        return repository.save(author).getId();
    }

    @Override
    public AuthorDto findByMail(String email) {
        return AuthorDto.toDto(repository.findByEmail(email).orElseThrow(() -> new EntityNotFoundException(email)));
    }

    @Override
    public AuthenticationResponse register(AuthorDto authorDto) {
        objectsValidator.validate(authorDto);
        Author author = AuthorDto.toEntity(authorDto);
        author.setCreatedAt(LocalDateTime.now());
        author.setUpdatedAt(LocalDateTime.now());
        author.setPassword(passwordEncoder.encode(authorDto.getPassword()));
        author.setIsValidated(false);
        author.setRole(findOrCreateRole("simple_author"));
        var savedAuthor = repository.save(author);
        Map<String, Object> claims = new HashMap<>();
        claims.put("authorId", savedAuthor.getId());
        claims.put("fullName", savedAuthor.getFirstName() + " " + savedAuthor.getLastName());
        claims.put("mail", authorDto.getEmail());
        String token = jwtUtils.generateToken(savedAuthor, claims);
        return AuthenticationResponse.builder().token(token).build();
    }

    private Role findOrCreateRole(String roleName){
        Role role = roleRepository.findByName(roleName).orElse(null);
        if(role ==null){
          role = roleRepository.save(Role.builder().name(roleName).build());
        }
        return role;
    }

    @Override
    public AuthenticationResponse authenticate(AuthenticationRequestDto request) {
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword()));
        final Author author = authorRepository.findByEmail(request.getEmail()).get();
        Map<String, Object> claims = new HashMap<>();
        claims.put("authorId", author.getId());
        claims.put("fullName", author.getFirstName() + " " + author.getLastName());
        String token = jwtUtils.generateToken(author, claims);
        return new AuthenticationResponse(token);
    }
}
