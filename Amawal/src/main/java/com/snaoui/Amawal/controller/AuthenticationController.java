package com.snaoui.Amawal.controller;

import com.snaoui.Amawal.dto.AuthenticationRequestDto;
import com.snaoui.Amawal.dto.AuthenticationResponse;
import com.snaoui.Amawal.dto.AuthorDto;
import com.snaoui.Amawal.service.AuthorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthenticationController {

    private final AuthorService authorService;

    @PostMapping("/registrations")
    public ResponseEntity<AuthenticationResponse> register(@RequestBody AuthorDto authorDto) {
        return ResponseEntity.ok(authorService.register(authorDto));
    }

    @PostMapping("/authentications")
    public ResponseEntity<AuthenticationResponse> authenticate(@RequestBody AuthenticationRequestDto request) {
        return ResponseEntity.ok(authorService.authenticate(request));
    }

}
