package org.example.minigames.strategy;

import java.util.Random;


public class NormalAttackStrategy implements AttackStrategy {
    @Override
    public int computeDamage(int baseDamage, Random rnd) {
        int variance = Math.max(0, baseDamage / 5);
        if (variance == 0) return baseDamage;
        return baseDamage - variance + rnd.nextInt(variance * 2 + 1);
    }
}
