package org.example.minigames;

public class Monster {
    private final MonsterType monsterType;
    private int hp;
    private int damage;
    private int reward;
    private double spawnChance;

    public Monster(MonsterType monsterType, int hp, int damage, int reward, double spawnChance) {
        this.monsterType = monsterType;
        this.hp = hp;
        this.damage = damage;
        this.reward = reward;
        this.spawnChance = spawnChance;
    }

    public MonsterType getMonsterType() {
        return monsterType;
    }

    public int getHp() {
        return hp;
    }

    public void takeDamage(int amount) {
        if (amount <= 0) return;
        hp = Math.max(0, hp - amount);
    }

    public boolean isDead() {
        return hp <= 0;
    }

    public int getDamage() {
        return damage;
    }

    public int getReward() {
        return reward;
    }

    public double getSpawnChance() {
        return spawnChance;
    }
}
