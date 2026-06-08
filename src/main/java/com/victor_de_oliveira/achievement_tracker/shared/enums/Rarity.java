package com.victor_de_oliveira.achievement_tracker.shared.enums;

public enum Rarity {
    COMMON(50),
    RARE(150),
    EPIC(300),
    LEGENDARY(500);

    private final Integer points;

    Rarity(Integer points) {
        this.points = points;
    }

    public Integer getPoints() {
        return points;
    }
}