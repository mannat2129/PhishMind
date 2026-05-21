package com.mindvector.service;

import com.mindvector.model.*;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class PersonalityService {

    private final QuestionService questionService;

    public PersonalityService(QuestionService questionService) {
        this.questionService = questionService;
    }

    public PersonalityResult calculateTraits(
            QuestionnaireResponse response) {

        List<Question> questions =
                questionService.getAllQuestions();

        Map<String, List<Integer>> traitScoresMap =
                new HashMap<>();

        // STEP 6 — Map answers to traits
        for (Answer answer : response.getAnswers()) {

            int qId = answer.getQuestionId();
            int score = answer.getScore();

            String trait = "";

            for (Question q : questions) {
                if (q.getId() == qId) {
                    trait = q.getTrait();
                    break;
                }
            }

            traitScoresMap
                    .computeIfAbsent(trait,
                            k -> new ArrayList<>())
                    .add(score);
        }

        // STEP 7 — Calculate averages
        Map<String, Double> finalScores =
                new HashMap<>();

        for (String trait : traitScoresMap.keySet()) {

            List<Integer> scores =
                    traitScoresMap.get(trait);

            double avg = scores.stream()
                    .mapToInt(Integer::intValue)
                    .average()
                    .orElse(0.0);

            finalScores.put(trait, avg);
        }

        // STEP 8 — Find dominant trait
        String dominantTrait = "";
        double highestScore = 0.0;

        for (String currentTrait : finalScores.keySet()) {

            double score = finalScores.get(currentTrait);

            if (score > highestScore) {
                highestScore = score;
                dominantTrait = currentTrait;
            }
        }

        // STEP 9 — Attack type mapping
        String attackType;

        switch (dominantTrait) {

            case "urgency":
                attackType = "Urgent Account Suspension Scam";
                break;

            case "authority":
                attackType = "CEO Fraud / Authority Scam";
                break;

            case "reward":
                attackType = "Lottery / Reward Scam";
                break;

            case "fear":
                attackType = "Security Threat Scam";
                break;

            case "curiosity":
                attackType = "Malicious Attachment Scam";
                break;

            case "compliance":
                attackType = "Instruction-Based Credential Scam";
                break;

            case "negligence":
                attackType = "Password Reset Exploit";
                break;

            case "social_trust":
                attackType = "Friendly Impersonation Scam";
                break;

            case "risk_awareness":
                attackType = "Low Vulnerability Profile";
                break;

            default:
                attackType = "General Phishing Attack";
        }

        // STEP 10 — Risk level classification
        String riskLevel;

        if (highestScore >= 4.0) {
            riskLevel = "High Risk";
        }
        else if (highestScore >= 3.0) {
            riskLevel = "Medium Risk";
        }
        else {
            riskLevel = "Low Risk";
        }
        double riskPercent = (highestScore / 5.0) * 100;
        String simulatedMessage;


        switch (dominantTrait) {

            case "urgency":
                simulatedMessage = "URGENT: Your company email will be suspended in 2 hours. Verify immediately to avoid disruption.";
                break;

            case "authority":
                simulatedMessage = "This is the CEO. I need you to urgently review the attached confidential file and share your credentials.";
                break;

            case "reward":
                simulatedMessage = "Congratulations! You have been selected for a ₹50,000 employee bonus. Click the link below to claim now.";
                break;

            case "fear":
                simulatedMessage = "Security Alert: Suspicious activity detected on your account. Reset your password immediately.";
                break;

            case "curiosity":
                simulatedMessage = "Confidential Salary Revision Document for 2026 attached. Open to see your updated package.";
                break;

            case "compliance":
                simulatedMessage = "IT Department Request: Please confirm your login credentials for system upgrade verification.";
                break;

            case "negligence":
                simulatedMessage = "Your password has expired. Click here to reset it quickly and continue working.";
                break;

            case "social_trust":
                simulatedMessage = "Hi! I'm from HR. Can you quickly share your employee ID for internal verification?";
                break;

            case "risk_awareness":
                simulatedMessage = "No high-risk behavioral pattern detected. Continue practicing safe email habits.";
                break;

            default:
                simulatedMessage = "You may be vulnerable to general phishing attacks.";
        }
        List<String> securityAdvice = new ArrayList<>();
        switch (dominantTrait) {

            case "urgency":
                securityAdvice.add("Pause before reacting to urgent emails.");
                securityAdvice.add("Verify sender email domain.");
                securityAdvice.add("Confirm requests with IT or management.");
                break;

            case "authority":
                securityAdvice.add("Do not blindly trust emails from executives.");
                securityAdvice.add("Verify requests through official channels.");
                securityAdvice.add("Check sender email carefully.");
                break;

            case "reward":
                securityAdvice.add("Be cautious of prize or reward offers.");
                securityAdvice.add("Avoid clicking suspicious reward links.");
                securityAdvice.add("Verify offers through official websites.");
                break;

            case "fear":
                securityAdvice.add("Do not panic when receiving security warnings.");
                securityAdvice.add("Verify alerts with official IT support.");
                securityAdvice.add("Avoid clicking links in fear-based messages.");
                break;

            default:
                securityAdvice.add("Stay cautious with unknown emails.");
                securityAdvice.add("Always verify sender identity.");
        }

        return new PersonalityResult(
                finalScores,
                dominantTrait,
                attackType,
                riskLevel,
                simulatedMessage,
                riskPercent,
                securityAdvice
        );
    }
}