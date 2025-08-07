package com.snaoui.Amawal.controller;

import com.snaoui.Amawal.dto.AuthorDto;
import com.snaoui.Amawal.exceptions.MyCustomException;
import com.snaoui.Amawal.service.AuthorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/authors")
@RequiredArgsConstructor
public class AuthorController {

    private final AuthorService authorService;

    @GetMapping
    public List<AuthorDto> getAuthors() {
        return authorService.findAll();
    }


    @PostMapping
    @ResponseBody
    public Integer save(@RequestBody AuthorDto authorDto) {
        return authorService.save(authorDto);
    }

    @PatchMapping("/validate/{authorId}")
    @ResponseBody
    public Integer validateAuthor(@PathVariable Integer authorId){
        return authorService.validate(authorId);
    }

    @DeleteMapping("/{authorId}")
    @ResponseBody
    public void deleteAuthor(@PathVariable Integer authorId){
        authorService.delete(authorId);
    }

    @GetMapping("/{email}")
    public AuthorDto finByMail(@PathVariable String email) {
        return authorService.findByMail(email);
    }

}
