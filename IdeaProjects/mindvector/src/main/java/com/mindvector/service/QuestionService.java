package com.mindvector.service;

import com.mindvector.model.Question;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class QuestionService {

    public List<Question> getAllQuestions() {

        List<Question> questions = new ArrayList<>();

        questions.add(new Question(
                1,
                "I react quickly to urgent emails without much thought.",
                "urgency"
        ));

        questions.add(new Question(
                2,
                "Deadlines make me take fast decisions.",
                "urgency"
        ));

        questions.add(new Question(
                3,
                "I trust instructions coming from senior authorities.",
                "authority"
        ));

        questions.add(new Question(
                4,
                "I rarely question requests from management.",
                "authority"
        ));

        questions.add(new Question(
                5,
                "I get excited about reward or cashback offers.",
                "reward"
        ));

        questions.add(new Question(
                6,
                "I would click links promising financial benefits.",
                "reward"
        ));

        questions.add(new Question(
                7,
                "Security warnings make me anxious.",
                "fear"
        ));

        questions.add(new Question(
                8,
                "I act immediately if my account is threatened.",
                "fear"
        ));

        questions.add(new Question(
                9,
                "I open unknown attachments out of curiosity.",
                "curiosity"
        ));

        questions.add(new Question(
                10,
                "I explore links even if I am unsure of the source.",
                "curiosity"
        ));

        questions.add(new Question(
                11,
                "I follow instructions without verifying much.",
                "compliance"
        ));

        questions.add(new Question(
                12,
                "I believe workplace requests should not be questioned.",
                "compliance"
        ));

        questions.add(new Question(
                13,
                "I reuse passwords across platforms.",
                "negligence"
        ));

        questions.add(new Question(
                14,
                "I ignore cybersecurity training emails.",
                "negligence"
        ));

        questions.add(new Question(
                15,
                "I trust people easily in professional communication.",
                "social_trust"
        ));

        questions.add(new Question(
                16,
                "Friendly emails make me comfortable sharing info.",
                "social_trust"
        ));

        questions.add(new Question(
                17,
                "I verify links before clicking them.",
                "risk_awareness"
        ));

        questions.add(new Question(
                18,
                "I check sender authenticity before responding.",
                "risk_awareness"
        ));

        return questions;
    }
}

