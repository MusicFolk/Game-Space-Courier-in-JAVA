package org.example.minigames.strategy;

import java.util.Random;


public class BerserkAttackStrategy implements AttackStrategy {
    @Override
    public int computeDamage(int baseDamage, Random rnd) {
        // 20% chance to deal +50% damage, otherwise normal variance
        if (rnd.nextInt(100) < 20) {
            return (int) Math.round(baseDamage * 1.5);
        }
        int variance = Math.max(0, baseDamage / 3);
        if (variance == 0) return baseDamage;
        return baseDamage - variance + rnd.nextInt(variance * 2 + 1);
    }
}
