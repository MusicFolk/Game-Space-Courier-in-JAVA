package org.example;

public class Mission {
    private final String missionName;
    private final int areas;
    private final int reward;
    private final double baseEventChance;

    public Mission(String missionName, int areas, int reward, double baseEventChance) {
        this.missionName = missionName;
        this.areas = areas;
        this.reward = reward;
        this.baseEventChance = baseEventChance;
    }

    public String getMissionName() {
        return missionName;
    }

    public int getAreas() {
        return areas;
    }

    public int getReward() {
        return reward;
    }

    public double getBaseEventChance() {
        return baseEventChance;
    }

    public static Mission easy(double difficultyMultiplier) {
        return new Mission("Short travel", 8, 200, 0.10 * difficultyMultiplier);
    }

    public static Mission normal(double difficultyMultiplier) {
        return new Mission("Medium travel", 12, 350, 0.20 * difficultyMultiplier);
    }

    public static Mission hard(double difficultyMultiplier) {
        return new Mission("Long travel", 18, 600, 0.25 * difficultyMultiplier);
    }
}
