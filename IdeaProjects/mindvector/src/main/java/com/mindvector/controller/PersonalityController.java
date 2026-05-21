package com.mindvector.controller;

import com.mindvector.model.*;
import com.mindvector.service.PersonalityService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/analyze")
public class PersonalityController {

    private final PersonalityService personalityService;

    public PersonalityController(
            PersonalityService personalityService) {
        this.personalityService = personalityService;
    }

    @PostMapping
    public PersonalityResult analyze(
            @RequestBody QuestionnaireResponse response) {

        return personalityService
                .calculateTraits(response);
    }
}