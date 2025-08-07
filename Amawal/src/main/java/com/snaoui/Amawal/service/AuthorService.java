package com.snaoui.Amawal.service;

import com.snaoui.Amawal.dto.AuthenticationRequestDto;
import com.snaoui.Amawal.dto.AuthenticationResponse;
import com.snaoui.Amawal.dto.AuthorDto;

public interface AuthorService  extends AbstractService<AuthorDto>{

    AuthorDto findByMail(String email);

    AuthenticationResponse register(AuthorDto authorDto);

    AuthenticationResponse authenticate(AuthenticationRequestDto request);
}
