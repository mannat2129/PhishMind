package com.mindvector.model;

import java.util.List;
import java.util.Map;

public class PersonalityResult {

    private Map<String, Double> traitScores;
    private String dominantTrait;
    private String attackType;
    private String riskLevel;
    private String simulatedMessage;
    private double riskPercent;
    private List<String> securityAdvice;

    public PersonalityResult(
            Map<String, Double> traitScores,
            String dominantTrait,
            String attackType,
            String riskLevel,
            String simulatedMessage,
            double riskPercent,
            List<String> securityAdvice) {

        this.traitScores = traitScores;
        this.dominantTrait = dominantTrait;
        this.attackType = attackType;
        this.riskLevel = riskLevel;
        this.simulatedMessage = simulatedMessage;
        this.riskPercent = riskPercent;
        this.securityAdvice = securityAdvice;
    }

    public Map<String, Double> getTraitScores() {
        return traitScores;
    }

    public String getDominantTrait() {
        return dominantTrait;
    }

    public String getAttackType() {
        return attackType;
    }

    public String getRiskLevel() {
        return riskLevel;
    }

    public String getSimulatedMessage() {
        return simulatedMessage;
    }
    public double getRiskPercent() {
        return riskPercent;
    }
    public List<String> getSecurityAdvice() {
        return securityAdvice;
    }
}