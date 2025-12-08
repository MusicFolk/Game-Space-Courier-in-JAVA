package org.example;

public class Player {
    private double difficultyMultiplier = 1.0;
    private int score = 0;
    private int credits = 0;

    public double getDifficultyMultiplier() {
        return difficultyMultiplier;
    }

    public void setDifficultyMultiplier(double difficultyMultiplier) {
        this.difficultyMultiplier = difficultyMultiplier;
    }

    public int getScore() {
        return score;
    }

    public void addScore(int amount) {
        this.score += Math.max(0, amount);
    }

    public int getCredits() {
        return credits;
    }

    public void addCredits(int amount) {
        this.credits += Math.max(0, amount);
    }

    public boolean spendCredits(int amount) {
        if (amount <= 0) return true;
        if (credits >= amount) {
            credits -= amount;
            return true;
        }
        return false;
    }
}
