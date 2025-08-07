package com.snaoui.Amawal.controller;

import com.snaoui.Amawal.dto.WordDto;
import com.snaoui.Amawal.service.WordService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/words")
@RequiredArgsConstructor
public class WordController {

    private static final Logger LOGGER = LoggerFactory.getLogger(WordController.class);

    private final WordService wordService;

    @GetMapping
    public List<WordDto> word() {
        return wordService.findAll();
    }

    @PostMapping
    public void add(@RequestBody WordDto wordDto) {
        LOGGER.info("Adding word: {}", wordDto);
        wordService.save(wordDto);
    }

}
